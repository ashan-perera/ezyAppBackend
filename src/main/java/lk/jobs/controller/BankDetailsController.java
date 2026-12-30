package lk.jobs.controller;

import lk.jobs.dto.request.BankDetailsRequest;
import lk.jobs.dto.request.BankDetailsUpdateRequest;
import lk.jobs.dto.response.BankDetailsResponse;
import lk.jobs.service.BankDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

@RequestMapping("BankDetails")
@RestController
@CrossOrigin
public class BankDetailsController {

    @Autowired
    private BankDetailsService bankDetailsService;


    @PostMapping
    public ResponseEntity<BankDetailsResponse> save(@Valid @RequestBody BankDetailsRequest request){
        BankDetailsResponse save = bankDetailsService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<BankDetailsResponse> update(@Valid @RequestBody BankDetailsUpdateRequest request){
        BankDetailsResponse updated = bankDetailsService.update(request);
        if(updated==null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("{id}")
    public ResponseEntity<BankDetailsResponse> getById(@PathVariable("id") @NotBlank Integer id){
        BankDetailsResponse get = bankDetailsService.getById(id);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }


    @GetMapping()
    public ResponseEntity<List<BankDetailsResponse>> getAll(){
        List<BankDetailsResponse> getall = bankDetailsService.getAll();
        return ResponseEntity.ok(getall);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Integer> delete(@PathVariable("id") @NotBlank Integer id){
        int deleted = bankDetailsService.delete(id);
        if(deleted==0){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deleted);
    }
}