package lk.jobs.controller;

import lk.jobs.dto.response.PerUserResponse;
import lk.jobs.dto.response.PlanResponse;
import lk.jobs.service.PlanDetailsService;
import lk.jobs.service.PolicyDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RequestMapping({"Plan"})
@RestController
@CrossOrigin
public class PlanController {
    @Autowired
    PlanDetailsService planDetailsService;
    @GetMapping
    public ResponseEntity<List<PlanResponse>> getAll() {
        List<PlanResponse> getall = this.planDetailsService.getDetails();
        return ResponseEntity.ok(getall);
    }
}
