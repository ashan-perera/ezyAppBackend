package lk.jobs.controller;

import lk.jobs.dto.request.BankBranchDetailsRequest;
import lk.jobs.dto.request.BankBranchDetailsUpdateRequest;
import lk.jobs.dto.response.BankBranchDetailsResponse;
import lk.jobs.service.BankBranchDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

@RequestMapping("BankBranchDetails")
@RestController
@CrossOrigin
public class BankBranchDetailsController {

    @Autowired
    private BankBranchDetailsService bankBranchDetailsService;


    @PostMapping
    public ResponseEntity<BankBranchDetailsResponse> save(@Valid @RequestBody BankBranchDetailsRequest request){
        BankBranchDetailsResponse save = bankBranchDetailsService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<BankBranchDetailsResponse> update(@Valid @RequestBody BankBranchDetailsUpdateRequest request){
        BankBranchDetailsResponse updated = bankBranchDetailsService.update(request);
        if(updated==null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("{id}")
    public ResponseEntity<BankBranchDetailsResponse> getById(@PathVariable("id") @NotBlank Integer id){
        BankBranchDetailsResponse get = bankBranchDetailsService.getById(id);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }


    @GetMapping()
    public ResponseEntity<List<BankBranchDetailsResponse>> getAll(){
        List<BankBranchDetailsResponse> getall = bankBranchDetailsService.getAll();
        return ResponseEntity.ok(getall);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Integer> delete(@PathVariable("id") @NotBlank Integer id){
        int deleted = bankBranchDetailsService.delete(id);
        if(deleted==0){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deleted);
    }
}