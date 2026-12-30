package lk.jobs.service.impl;

import lk.jobs.dto.request.BankBranchDetailsRequest;
import lk.jobs.dto.request.BankBranchDetailsUpdateRequest;
import lk.jobs.dto.response.BankBranchDetailsResponse;
import lk.jobs.entity.BankBranchDetails;
import lk.jobs.repository.BankBranchDetailsRepository;
import lk.jobs.service.BankBranchDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BankBranchDetailsServiceImpl implements BankBranchDetailsService {

    @Autowired
    private BankBranchDetailsRepository bankBranchDetailsRepository;



    @Override
@Transactional
    public BankBranchDetailsResponse save(BankBranchDetailsRequest request) {

        BankBranchDetails bankBranchDetails=new BankBranchDetails();
bankBranchDetails.setBankCode(request.getBankCode());
bankBranchDetails.setBranchCode(request.getBranchCode());
bankBranchDetails.setBranchName(request.getBranchName());
//bankBranchDetails.setIsDeleted(Deleted.NO);
BankBranchDetails save=bankBranchDetailsRepository.save(bankBranchDetails);

        return convert(save);
    }

    @Override
    @Transactional
    public BankBranchDetailsResponse update(BankBranchDetailsUpdateRequest request) {

BankBranchDetails bankBranchDetails = bankBranchDetailsRepository.findById(request.getIdbankBranchDetails()).orElse(null);
        if(bankBranchDetails==null){
            return null;
        }

bankBranchDetails.setIdbankBranchDetails(request.getIdbankBranchDetails());
bankBranchDetails.setIdbankBranchDetails(request.getIdbankBranchDetails());
bankBranchDetails.setBankCode(request.getBankCode());
bankBranchDetails.setBranchCode(request.getBranchCode());
bankBranchDetails.setBranchName(request.getBranchName());
BankBranchDetails updated=bankBranchDetailsRepository.save(bankBranchDetails);

        return (convert(updated));
    }

    @Override
    public BankBranchDetailsResponse getById(Integer id) {

       return bankBranchDetailsRepository.findById(id).map(BankBranchDetailsServiceImpl::convert).orElse(null);
    }

    @Override
    public List<BankBranchDetailsResponse> getAll() {
       // List<BankBranchDetailsResponse>  ls=new ArrayList<>();
        //return (List)this.perUserRepository.findAll().stream().map(PerUserServiceImpl::convert).collect(Collectors.toList());

         // return  (List)this.bankBranchDetailsRepository.findAll()
            //   .stream().map(BankBranchDetailsServiceImpl::convert).collect(Collectors.toList());
        return this.bankBranchDetailsRepository.findAll().stream()
                .map(entity -> {
                    BankBranchDetailsResponse response = BankBranchDetailsServiceImpl.convert(entity);
                    System.out.println(response);
                    return response;
                })
                .collect(Collectors.toList());
    }


    @Override
    @Transactional
    public Integer delete(Integer id) {

BankBranchDetails got=bankBranchDetailsRepository.findById(id).orElse(null);
        if(got==null){
            return 0;
        }
       // got.setIsDeleted(Deleted.YES);
        bankBranchDetailsRepository.save(got);

        return  1;
    }

private static BankBranchDetailsResponse convert(BankBranchDetails bankBranchDetails){

        BankBranchDetailsResponse typeResponse=new BankBranchDetailsResponse();
typeResponse.setIdbankBranchDetails(bankBranchDetails.getIdbankBranchDetails());
typeResponse.setBankCode(bankBranchDetails.getBankCode());
typeResponse.setBranchCode(bankBranchDetails.getBranchCode());
typeResponse.setBranchName(bankBranchDetails.getBranchName());
        typeResponse.setIdbankBranchDetails(bankBranchDetails.getIdbankBranchDetails());
    typeResponse.setBankbranchtotal(bankBranchDetails.getBranchCode()+" "+bankBranchDetails.getBranchName()+"-"+bankBranchDetails.getBankCode());

    // typeResponse.setCreatedBy(bankBranchDetails.getCreatedBy());
       // typeResponse.setCreatedDateTime(ConvertUtils.convertDateToStr(bankBranchDetails.getCreatedDateTime()));
      //  typeResponse.setModifiedBy(bankBranchDetails.getModifiedBy());
       // typeResponse.setModifiedDateTime(ConvertUtils.convertDateToStr(bankBranchDetails.getModifiedDateTime()));
       // typeResponse.setIsDeleted(bankBranchDetails.getIsDeleted());

return typeResponse;
    }
}