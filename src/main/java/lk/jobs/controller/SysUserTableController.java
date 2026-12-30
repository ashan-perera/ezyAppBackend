package lk.jobs.controller;

import lk.jobs.dto.request.SysUserTableRequest;
import lk.jobs.dto.request.SysUserTableUpdateRequest;
import lk.jobs.dto.response.SysUserTableResponse;
import lk.jobs.service.SysUserTableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

@RequestMapping("SysUserTable")
@RestController
@CrossOrigin
public class SysUserTableController {

    @Autowired
    private SysUserTableService sysUserTableService;


    @PostMapping
    public ResponseEntity<SysUserTableResponse> save(@Valid @RequestBody SysUserTableRequest request){
        SysUserTableResponse save = sysUserTableService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<SysUserTableResponse> update(@Valid @RequestBody SysUserTableUpdateRequest request){
        SysUserTableResponse updated = sysUserTableService.update(request);
        if(updated==null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("{id}")
    public ResponseEntity<SysUserTableResponse> getById(@PathVariable("id") @NotBlank Integer id){
        SysUserTableResponse get = sysUserTableService.getById(id);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }

    @GetMapping("login/{username}/{password}")
    public ResponseEntity<SysUserTableResponse> getByUsernameAndPassword(@PathVariable("username") @NotBlank String username,@PathVariable("password") @NotBlank String password){
        SysUserTableResponse get = sysUserTableService.findByUsernameAndPassword(username,password);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }



    @GetMapping()
    public ResponseEntity<List<SysUserTableResponse>> getAll(){
        List<SysUserTableResponse> getall = sysUserTableService.getAll();
        return ResponseEntity.ok(getall);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Integer> delete(@PathVariable("id") @NotBlank Integer id){
        int deleted = sysUserTableService.delete(id);
        if(deleted==0){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deleted);
    }
}