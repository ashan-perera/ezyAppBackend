package lk.jobs.controller;

import lk.jobs.dto.response.PlanResponse;
import lk.jobs.dto.response.PolicyDetailsResponse;
import lk.jobs.dto.response.SalesOfficerResponse;
import lk.jobs.dto.response.nonSaleOfficerResponse;
import lk.jobs.service.PolicyDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping({"Policy"})
@RestController
@CrossOrigin
public class PolicyDetailsController {
    @Autowired
    PolicyDetailsService policyDetailsService;
    @GetMapping("{PolicyNo}")
    public ResponseEntity<PolicyDetailsResponse> getPolicy(@PathVariable("PolicyNo") String PolicyNo) {

        PolicyDetailsResponse pol = policyDetailsService.getDetails(PolicyNo);

        if (pol == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pol);
    }


    @GetMapping("DigitalUser")
    public ResponseEntity<List<SalesOfficerResponse>> getDigitalDetails() {

        List<SalesOfficerResponse> pol = policyDetailsService.getDigitalDetails();

        if (pol == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pol);
    }


    @GetMapping("DigitalNonSaleUser")
    public ResponseEntity<List<nonSaleOfficerResponse>> getDigitalNonSaleDetails() {

        List<nonSaleOfficerResponse> pol = policyDetailsService.getDigitalNonSaleDetails();

        if (pol == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(pol);
    }
}
