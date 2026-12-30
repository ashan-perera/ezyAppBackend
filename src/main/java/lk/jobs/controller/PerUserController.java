
package lk.jobs.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import lk.jobs.dto.request.PerUserRequest;
import lk.jobs.dto.request.PerUserUpdateRequest;
import lk.jobs.dto.response.PerUserResponse;
import lk.jobs.service.PerUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"PerUser"})
@RestController
@CrossOrigin
public class PerUserController {
    @Autowired
    private PerUserService perUserService;

    public PerUserController() {
    }

    @PostMapping
    public ResponseEntity<PerUserResponse> save(@Valid @RequestBody PerUserRequest request) {
        PerUserResponse save = this.perUserService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<PerUserResponse> update(@Valid @RequestBody PerUserUpdateRequest request) {
        PerUserResponse updated = this.perUserService.update(request);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @GetMapping({"{id}"})
    public ResponseEntity<PerUserResponse> getById(@PathVariable("id") @NotBlank Integer id) {
        PerUserResponse get = this.perUserService.getById(id);
        return get == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(get);
    }

    @GetMapping
    public ResponseEntity<List<PerUserResponse>> getAll() {
        List<PerUserResponse> getall = this.perUserService.getAll();
        return ResponseEntity.ok(getall);
    }

    @GetMapping({"login/{username}/{password}"})
    public ResponseEntity<PerUserResponse> getByUsernameAndPassword(@PathVariable("username") @NotBlank String username, @PathVariable("password") @NotBlank String password) {
        PerUserResponse get = this.perUserService.findByPercodeAndPw(username, password);
        return get == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(get);
    }

    @GetMapping("/Update")
    public ResponseEntity<ByteArrayResource> updateApkAssApp() {
        File apkFile = perUserService.versionUpdateAssApp();

        if (apkFile == null || !apkFile.exists()) {
            System.out.println("APK file not found. Returning 404.");
            return ResponseEntity.notFound().build();
        }

        try {
            Path path = Paths.get(apkFile.getAbsolutePath());
            ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));

            HttpHeaders headers = new HttpHeaders();
            headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
            headers.add("Pragma", "no-cache");
            headers.add("Expires", "0");
            headers.add("Content-Disposition", "attachment; filename=" + apkFile.getName());

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(apkFile.length())
                    .contentType(MediaType.parseMediaType("application/vnd.android.package-archive")) // Assuming APK is an Android package
                    .body(resource);
        } catch (IOException e) {
            System.out.println("Error occurred while reading APK file: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
