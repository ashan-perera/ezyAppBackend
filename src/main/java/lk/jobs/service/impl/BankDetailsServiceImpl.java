package lk.jobs.service.impl;

import lk.jobs.dto.request.BankDetailsRequest;
import lk.jobs.dto.request.BankDetailsUpdateRequest;
import lk.jobs.dto.response.BankDetailsResponse;
import lk.jobs.entity.BankDetails;
import lk.jobs.repository.BankDetailsRepository;
import lk.jobs.service.BankDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BankDetailsServiceImpl implements BankDetailsService {

    @Autowired
    private BankDetailsRepository bankDetailsRepository;



    @Override
@Transactional
    public BankDetailsResponse save(BankDetailsRequest request) {

        BankDetails bankDetails=new BankDetails();
bankDetails.setBankName(request.getBankName());
bankDetails.setBankCode(request.getBankCode());
bankDetails.setBranchCode(request.getBranchCode());
//bankDetails.setIsDeleted(Deleted.NO);
BankDetails save=bankDetailsRepository.save(bankDetails);

        return convert(save);
    }

    @Override
    @Transactional
    public BankDetailsResponse update(BankDetailsUpdateRequest request) {

BankDetails bankDetails = bankDetailsRepository.findById(request.getIdbankDetails()).orElse(null);
        if(bankDetails==null){
            return null;
        }

bankDetails.setIdbankDetails(request.getIdbankDetails());
bankDetails.setIdbankDetails(request.getIdbankDetails());
bankDetails.setBankName(request.getBankName());
bankDetails.setBankCode(request.getBankCode());
bankDetails.setBranchCode(request.getBranchCode());
BankDetails updated=bankDetailsRepository.save(bankDetails);

        return (convert(updated));
    }

    @Override
    public BankDetailsResponse getById(Integer id) {

       return bankDetailsRepository.findById(id).map(BankDetailsServiceImpl::convert).orElse(null);
    }

    @Override
    public List<BankDetailsResponse> getAll() {
       // List<BankDetailsResponse> lss= new ArrayList<>();
        return  (List)this.bankDetailsRepository.findAll().stream().map(BankDetailsServiceImpl::convert).collect(Collectors.toList());

//return lss;
    }


    @Override
    @Transactional
    public Integer delete(Integer id) {

BankDetails got=bankDetailsRepository.findById(id).orElse(null);
        if(got==null){
            return 0;
        }
      //  got.setIsDeleted(Deleted.YES);
        bankDetailsRepository.save(got);

        return  1;
    }

private static BankDetailsResponse convert(BankDetails bankDetails){

        BankDetailsResponse typeResponse=new BankDetailsResponse();
typeResponse.setIdbankDetails(bankDetails.getIdbankDetails());
typeResponse.setBankName(bankDetails.getBankName());
typeResponse.setBankCode(bankDetails.getBankCode());
typeResponse.setBranchCode(bankDetails.getBranchCode());
        typeResponse.setIdbankDetails(bankDetails.getIdbankDetails());
    typeResponse.setBranchCodetotal(bankDetails.getBankName()+"-"+bankDetails.getBankCode());

    //typeResponse.setCreatedBy(bankDetails.getCreatedBy());
       // typeResponse.setCreatedDateTime(ConvertUtils.convertDateToStr(bankDetails.getCreatedDateTime()));
       // typeResponse.setModifiedBy(bankDetails.getModifiedBy());
       // typeResponse.setModifiedDateTime(ConvertUtils.convertDateToStr(bankDetails.getModifiedDateTime()));
       // typeResponse.setIsDeleted(bankDetails.getIsDeleted());

return typeResponse;
    }
}