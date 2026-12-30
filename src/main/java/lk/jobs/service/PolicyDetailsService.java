package lk.jobs.service;

import lk.jobs.dto.response.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PolicyDetailsService {

    PolicyDetailsResponse getDetails(String policyNo);

    List<SalesOfficerResponse> getDigitalDetails();
   // DuedateResponse getDate(String policyNo);

    List<nonSaleOfficerResponse> getDigitalNonSaleDetails();

}
