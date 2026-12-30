package lk.jobs.service;

import lk.jobs.dto.request.BankBranchDetailsRequest;
import lk.jobs.dto.request.BankBranchDetailsUpdateRequest;
import lk.jobs.dto.response.BankBranchDetailsResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BankBranchDetailsService {

    BankBranchDetailsResponse save(BankBranchDetailsRequest request);

    BankBranchDetailsResponse update(BankBranchDetailsUpdateRequest request);

    BankBranchDetailsResponse getById(Integer id);

    List<BankBranchDetailsResponse> getAll();


    Integer delete(Integer id);
}