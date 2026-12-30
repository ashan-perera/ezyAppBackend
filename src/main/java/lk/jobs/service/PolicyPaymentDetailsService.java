package lk.jobs.service;

import lk.jobs.dto.request.PolicyPaymentDetailsRequest;
import lk.jobs.dto.request.PolicyPaymentDetailsUpdateRequest;
import lk.jobs.dto.response.MaxReciptResponse;
import lk.jobs.dto.response.PolicyDetailsResponse;
import lk.jobs.dto.response.PolicyPaymentDetailsResponse;
import lk.jobs.entity.PolicyPaymentDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface PolicyPaymentDetailsService {

    PolicyPaymentDetailsResponse save(PolicyPaymentDetailsRequest request);

    PolicyPaymentDetailsResponse update(PolicyPaymentDetailsUpdateRequest request);

    PolicyPaymentDetailsResponse getById(Integer id);

    List<PolicyPaymentDetailsResponse> getAll();
    List<PolicyPaymentDetailsResponse> getDetails(String policyNo);

    List<PolicyPaymentDetailsResponse> getUserBy(String createdBy);
    PolicyPaymentDetails findTopByOrderByIdDesc();
    MaxReciptResponse getMaxNO();
    List<PolicyPaymentDetailsResponse> findByCreatedByAndCreatedDateTimeBetween(String Creteby,LocalDate fromDate, LocalDate toDate);



}