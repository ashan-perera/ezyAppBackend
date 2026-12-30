package lk.jobs.controller;

import lk.jobs.dto.request.CoopLifeProspectiveRequest;
import lk.jobs.dto.request.CoopLifeProspectiveUpdateRequest;
import lk.jobs.dto.response.CoopLifeProspectiveResponse;
import lk.jobs.service.CoopLifeProspectiveService;
import lk.jobs.service.impl.CoopLifeProspectiveServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("CoopLifeProspective")
@RestController
@CrossOrigin
public class CoopLifeProspectiveController {

    @Autowired
    private CoopLifeProspectiveService coopLifeProspectiveService;


    @PostMapping
    public ResponseEntity<CoopLifeProspectiveResponse> save(@Valid @RequestBody CoopLifeProspectiveRequest request){
        CoopLifeProspectiveResponse save = coopLifeProspectiveService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<CoopLifeProspectiveResponse> update(@Valid @RequestBody CoopLifeProspectiveUpdateRequest request){
        CoopLifeProspectiveResponse updated = coopLifeProspectiveService.update(request);
        if(updated==null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("{id}")
    public ResponseEntity<CoopLifeProspectiveResponse> getById(@PathVariable("id") @NotBlank String id){
        CoopLifeProspectiveResponse get = coopLifeProspectiveService.getById(id);

        if(get==null){

            return  ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }


    @GetMapping()
    public ResponseEntity<List<CoopLifeProspectiveResponse>> getAll(){
        List<CoopLifeProspectiveResponse> getall = coopLifeProspectiveService.getAll();
        return ResponseEntity.ok(getall);
    }

    @GetMapping("BranchId/{id}")
    public ResponseEntity<List<CoopLifeProspectiveResponse>> findbranch(@PathVariable("id") @NotBlank String id) {
        List<CoopLifeProspectiveResponse> getall = coopLifeProspectiveService.findByBranchIdOrderByCreatedDateTimeDesc(id);
        return ResponseEntity.ok(getall);
    }



        @GetMapping("username/{username}")
        public ResponseEntity<List<CoopLifeProspectiveResponse>> findByCreatedByOrderByCreatedDateTimeDesc(@PathVariable("username") @NotBlank String username) {
            List<CoopLifeProspectiveResponse> getall = coopLifeProspectiveService.findByCreatedByOrderByCreatedDateTimeDesc(username);
            return ResponseEntity.ok(getall);
        }


        @GetMapping("RegionId/{id}")
    public ResponseEntity<List<CoopLifeProspectiveResponse>> findregon(@PathVariable("id") @NotBlank String id) {
        List<CoopLifeProspectiveResponse> getall = coopLifeProspectiveService.findByRegionIdOrderByCreatedDateTimeDesc(id);
        return ResponseEntity.ok(getall);
    }
    @GetMapping("BranchIdWithRange/{id}/{from}/{to}")
    public ResponseEntity<List<CoopLifeProspectiveResponse>> findbranchWithrange(@PathVariable("id") @NotBlank String id,@PathVariable("from") @NotBlank String from,@PathVariable("to") @NotBlank String to) {


        List<CoopLifeProspectiveResponse> getall = coopLifeProspectiveService.findByBranchIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(id,from,to);
        return ResponseEntity.ok(getall);
    }
    @GetMapping("RegionIdWithRange/{id}/{from}/{to}")
    public ResponseEntity<List<CoopLifeProspectiveResponse>> findregonWithrange(@PathVariable("id") @NotBlank String id,@PathVariable("from") @NotBlank String from,@PathVariable("to") @NotBlank String to) {
        List<CoopLifeProspectiveResponse> getall = coopLifeProspectiveService.findByRegionIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(id,from,to);
        return ResponseEntity.ok(getall);
    }

   // @DeleteMapping("{id}")
    //public ResponseEntity<Integer> delete(@PathVariable("id") @NotBlank Integer id){
     //   int deleted = coopLifeProspectiveService.delete(id);
     //   if(deleted==0){
       //     return  ResponseEntity.notFound().build();
       // }
      // return ResponseEntity.ok(deleted);
    //}
}