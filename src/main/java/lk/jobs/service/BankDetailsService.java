package lk.jobs.service;

import lk.jobs.dto.request.BankDetailsRequest;
import lk.jobs.dto.request.BankDetailsUpdateRequest;
import lk.jobs.dto.response.BankDetailsResponse;
import lk.jobs.dto.response.PerUserResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BankDetailsService {

    BankDetailsResponse save(BankDetailsRequest request);

    BankDetailsResponse update(BankDetailsUpdateRequest request);

    BankDetailsResponse getById(Integer id);

    List<BankDetailsResponse> getAll();


    Integer delete(Integer id);
}