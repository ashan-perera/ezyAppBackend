package lk.jobs.controller;

import lk.jobs.dto.request.PolicyPaymentDetailsRequest;
import lk.jobs.dto.request.PolicyPaymentDetailsUpdateRequest;
import lk.jobs.dto.response.MaxReciptResponse;
import lk.jobs.dto.response.PolicyPaymentDetailsResponse;
import lk.jobs.entity.PolicyPaymentDetails;
import lk.jobs.service.PolicyPaymentDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.io.Console;
import java.time.LocalDate;
import java.util.List;

@RequestMapping("PolicyPaymentDetails")
@RestController
@CrossOrigin
public class PolicyPaymentDetailsController {

    @Autowired
    private PolicyPaymentDetailsService policyPaymentDetailsService;


    @PostMapping
    public ResponseEntity<PolicyPaymentDetailsResponse> save(@Valid @RequestBody PolicyPaymentDetailsRequest request) {
        PolicyPaymentDetailsResponse save = policyPaymentDetailsService.save(request);
        return ResponseEntity.ok(save);
    }

    @PutMapping
    public ResponseEntity<PolicyPaymentDetailsResponse> update(@Valid @RequestBody PolicyPaymentDetailsUpdateRequest request) {
        PolicyPaymentDetailsResponse updated = policyPaymentDetailsService.update(request);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("id/{id}")
    public ResponseEntity<PolicyPaymentDetailsResponse> getById(@PathVariable("id") @NotBlank Integer id) {
        PolicyPaymentDetailsResponse get = policyPaymentDetailsService.getById(id);

        if (get == null) {

            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }


    @GetMapping("maxReciptNo")

    public ResponseEntity<MaxReciptResponse> getMaxNO() {
        MaxReciptResponse get = policyPaymentDetailsService.getMaxNO();

        if (get == null) {

            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }

    @GetMapping("policyNo/{policyNo}")
    public ResponseEntity<List<PolicyPaymentDetailsResponse>> getByPolicyNo(@PathVariable("policyNo") @NotBlank String policyNo) {
        List<PolicyPaymentDetailsResponse> get = policyPaymentDetailsService.getDetails(policyNo);

        if (get == null) {

            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }

    @GetMapping("createdBy/{Username}")
    public ResponseEntity<List<PolicyPaymentDetailsResponse>> getByCreatedBy(
            @PathVariable("Username") @NotBlank String createdBy) {

        // Automatically set date range: last 1 month
       // @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDate toDate = LocalDate.now();
        LocalDate fromDate = toDate.minusDays(1);

        List<PolicyPaymentDetailsResponse> results =
                policyPaymentDetailsService.findByCreatedByAndCreatedDateTimeBetween(createdBy, fromDate, toDate);

        if (results.isEmpty()) {
            return ResponseEntity.noContent().build();



        }
        //System.out.println(results.get(0).getCreatedDateTime());
        return ResponseEntity.ok(results);
    }


    @GetMapping()
    public ResponseEntity<List<PolicyPaymentDetailsResponse>> getAll() {
        List<PolicyPaymentDetailsResponse> getall = policyPaymentDetailsService.getAll();
        return ResponseEntity.ok(getall);
    }

    @GetMapping("DateRange/{createby}/{from}/{to}")
    public ResponseEntity<List<PolicyPaymentDetailsResponse>> findByCreatedByAndCreatedDateTimeBetween(@PathVariable("createby") @NotBlank String createby, @PathVariable("from") @NotBlank String from, @PathVariable("to") @NotBlank String to) {
        LocalDate localfrom = LocalDate.parse(from);
        LocalDate localto = LocalDate.parse(to);

        List<PolicyPaymentDetailsResponse> get = policyPaymentDetailsService.findByCreatedByAndCreatedDateTimeBetween(createby, localfrom, localto);

        if (get == null) {

            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(get);
    }

}