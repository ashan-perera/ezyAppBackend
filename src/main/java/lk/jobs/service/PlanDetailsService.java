package lk.jobs.service;

import lk.jobs.dto.response.PlanResponse;
import lk.jobs.dto.response.PolicyDetailsResponse;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface PlanDetailsService {
    List<PlanResponse> getDetails();
}
