package lk.jobs.controller;

import lk.jobs.dto.request.NewBusinessRequest;
import lk.jobs.dto.request.NewBusinessUpdateRequest;
import lk.jobs.dto.response.NewBusinessResponse;
import lk.jobs.service.NewBusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

@RequestMapping("NewBusiness")
@RestController
@CrossOrigin
public class NewBusinessController {

    @Autowired
    private NewBusinessService newBusinessService;


    @PostMapping
    public ResponseEntity<NewBusinessResponse> save(@Valid @RequestBody NewBusinessRequest request){
        NewBusinessResponse save = newBusinessService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<NewBusinessResponse> update(@Valid @RequestBody NewBusinessUpdateRequest request){
        NewBusinessResponse updated = newBusinessService.update(request);
        if(updated==null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("{id}")
    public ResponseEntity<NewBusinessResponse> getById(@PathVariable("id") @NotBlank Integer id){
        NewBusinessResponse get = newBusinessService.getById(id);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }


    @GetMapping()
    public ResponseEntity<List<NewBusinessResponse>> getAll(){
        List<NewBusinessResponse> getall = newBusinessService.getAll();
        return ResponseEntity.ok(getall);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Integer> delete(@PathVariable("id") @NotBlank Integer id){
        int deleted = newBusinessService.delete(id);
        if(deleted==0){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deleted);
    }
}