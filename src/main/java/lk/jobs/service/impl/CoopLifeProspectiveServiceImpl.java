package lk.jobs.service.impl;

import lk.jobs.dto.request.CoopLifeProspectiveRequest;
import lk.jobs.dto.request.CoopLifeProspectiveUpdateRequest;

import lk.jobs.dto.response.CoopLifeProspectiveResponse;
import lk.jobs.entity.CoopLifeProspective;
import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lk.jobs.repository.CoopLifeProspectiveRepository;
import lk.jobs.service.CoopLifeProspectiveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoopLifeProspectiveServiceImpl implements CoopLifeProspectiveService {

    @Autowired
    private CoopLifeProspectiveRepository coopLifeProspectiveRepository;


    @Override
    @Transactional
    public CoopLifeProspectiveResponse save(CoopLifeProspectiveRequest request) {
        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

        CoopLifeProspective coopLifeProspective = new CoopLifeProspective();
        coopLifeProspective.setName(request.getName());
        coopLifeProspective.setNic(request.getNic().toUpperCase());
        coopLifeProspective.setAddress(request.getAddress());
        coopLifeProspective.setMobile(request.getMobile());
        coopLifeProspective.setStatus(Status.ACTIVE);
        coopLifeProspective.setStatusType(request.getStatusType());
        coopLifeProspective.setIsDeleted(Deleted.NO);
        //coopLifeProspective.setFamilyDetails(request.getFamilyDetails());
        coopLifeProspective.setTypeOfInsurance(request.getTypeOfInsurance());
        coopLifeProspective.setPresentInsurer(request.getPresentInsurer());
       // coopLifeProspective.setPresentInsuDetails(request.getPresentInsuDetails());
        coopLifeProspective.setSpouseAge(request.getSpouseAge());
        coopLifeProspective.setNoOfFamilyMembers(request.getNoOfFamilyMembers());
        coopLifeProspective.setNoOfChild(request.getNoOfChild());
       // coopLifeProspective.setPaymentMethod(request.getPaymentMethod());
        coopLifeProspective.setMonthlyIncome(request.getMonthlyIncome());
        coopLifeProspective.setMonthlyExpences(request.getMonthlyExpences());
        coopLifeProspective.setRemark(request.getRemark());
        coopLifeProspective.setCreatedBy(request.getCreatedBy());
        coopLifeProspective.setCreatedDateTime((new Date()));
        coopLifeProspective.setBranchId(request.getBranchId());
        coopLifeProspective.setRegionId(request.getRegionId());



        CoopLifeProspective save = coopLifeProspectiveRepository.save(coopLifeProspective);

        return convert(save);
    }

    @Override
    @Transactional
    public CoopLifeProspectiveResponse update(CoopLifeProspectiveUpdateRequest request) {

        CoopLifeProspective coopLifeProspective = coopLifeProspectiveRepository.findById(request.getId()).orElse(null);
        if (coopLifeProspective == null) {
            return null;
        }

        coopLifeProspective.setId(request.getId());
        coopLifeProspective.setId(request.getId());
        coopLifeProspective.setName(request.getName());
        coopLifeProspective.setNic(request.getNic().toUpperCase());
        coopLifeProspective.setAddress(request.getAddress());
        coopLifeProspective.setMobile(request.getMobile());
        coopLifeProspective.setStatus(Status.ACTIVE);
        coopLifeProspective.setStatusType(request.getStatusType());
        coopLifeProspective.setIsDeleted(Deleted.NO);
       // coopLifeProspective.setFamilyDetails(request.getFamilyDetails());
        coopLifeProspective.setTypeOfInsurance(request.getTypeOfInsurance());
        coopLifeProspective.setPresentInsurer(request.getPresentInsurer());
       // coopLifeProspective.setPresentInsuDetails(request.getPresentInsuDetails());
        coopLifeProspective.setSpouseAge(request.getSpouseAge());
        coopLifeProspective.setNoOfFamilyMembers(request.getNoOfFamilyMembers());
        coopLifeProspective.setNoOfChild(request.getNoOfChild());
       // coopLifeProspective.setPaymentMethod(request.getPaymentMethod());
        coopLifeProspective.setMonthlyIncome(request.getMonthlyIncome());
        coopLifeProspective.setMonthlyExpences(request.getMonthlyExpences());
        coopLifeProspective.setRemark(request.getRemark());
        coopLifeProspective.setModifiedBy(request.getModifyedBy());
        coopLifeProspective.setModifiedDateTime((new Date()));
        coopLifeProspective.setBranchId(request.getBranchId());
        coopLifeProspective.setRegionId(request.getRegionId());

        CoopLifeProspective updated = coopLifeProspectiveRepository.save(coopLifeProspective);

        return (convert(updated));
    }

    @Override
    public CoopLifeProspectiveResponse getById(String id) {

        return coopLifeProspectiveRepository.findById(id).map(CoopLifeProspectiveServiceImpl::convert).orElse(null);
    }


    @Override
    public List<CoopLifeProspectiveResponse> getAll() {

        return coopLifeProspectiveRepository.findAll()
                .stream().map(CoopLifeProspectiveServiceImpl::convert).collect(Collectors.toList());

    }

    @Override
    public List<CoopLifeProspectiveResponse> findByBranchIdOrderByCreatedDateTimeDesc(String branchId) {

        return coopLifeProspectiveRepository.findByBranchIdOrderByCreatedDateTimeDesc(branchId).stream().map(CoopLifeProspectiveServiceImpl::convert).collect(Collectors.toList());

    }

    @Override
    public List<CoopLifeProspectiveResponse> findByRegionIdOrderByCreatedDateTimeDesc(String regionId) {
        return coopLifeProspectiveRepository.findByRegionIdOrderByCreatedDateTimeDesc(regionId).stream().map(CoopLifeProspectiveServiceImpl::convert).collect(Collectors.toList());
 }

    @Override
    public List<CoopLifeProspectiveResponse> findByBranchIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String branchId, String from, String to) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        List<CoopLifeProspectiveResponse> quotationResponses = null;
        try {
            quotationResponses = coopLifeProspectiveRepository.findByBranchIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(branchId, sdf.parse(from), sdf.parse(to)).stream().map(CoopLifeProspectiveServiceImpl::convert).collect(Collectors.toList());
        }
     catch ( ParseException e)
    {
        e.printStackTrace();
    }
        return quotationResponses;
    }


    @Override
    public List<CoopLifeProspectiveResponse> findByRegionIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String regionId, String from, String to) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        List<CoopLifeProspectiveResponse> quotationResponses = null;
        try {
            quotationResponses= coopLifeProspectiveRepository.findByRegionIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(regionId,sdf.parse(from),sdf.parse(to)).stream().map(CoopLifeProspectiveServiceImpl::convert).collect(Collectors.toList());
        }
        catch ( ParseException e)
        {
            e.printStackTrace();
        }
        return quotationResponses;

    }

    @Override
    public List<CoopLifeProspectiveResponse> findByCreatedByOrderByCreatedDateTimeDesc(String createdby) {
        return coopLifeProspectiveRepository.findByCreatedByOrderByCreatedDateTimeDesc(createdby).stream().map(CoopLifeProspectiveServiceImpl::convert).collect(Collectors.toList());



    }


    private static CoopLifeProspectiveResponse convert(CoopLifeProspective coopLifeProspective) {
        DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        CoopLifeProspectiveResponse typeResponse = new CoopLifeProspectiveResponse();
        typeResponse.setId(coopLifeProspective.getId());
        typeResponse.setName(coopLifeProspective.getName());
        typeResponse.setNic(coopLifeProspective.getNic());
        typeResponse.setAddress(coopLifeProspective.getAddress());
        typeResponse.setMobile(coopLifeProspective.getMobile());
        typeResponse.setStatusType(coopLifeProspective.getStatusType());
       // typeResponse.setStatus(Status.ACTIVE);
       // typeResponse.setIsDeleted(Deleted.NO);
       // typeResponse.setFamilyDetails(coopLifeProspective.getFamilyDetails());
        typeResponse.setTypeOfInsurance(coopLifeProspective.getTypeOfInsurance());
        typeResponse.setPresentInsurer(coopLifeProspective.getPresentInsurer());
        //typeResponse.setPresentInsuDetails(coopLifeProspective.getPresentInsuDetails());
        typeResponse.setSpouseAge(coopLifeProspective.getSpouseAge());
        typeResponse.setNoOfFamilyMembers(coopLifeProspective.getNoOfFamilyMembers());
        typeResponse.setNoOfChild(coopLifeProspective.getNoOfChild());
       // typeResponse.setPaymentMethod(coopLifeProspective.getPaymentMethod());
        typeResponse.setMonthlyIncome(coopLifeProspective.getMonthlyIncome());
        typeResponse.setMonthlyExpences(coopLifeProspective.getMonthlyExpences());
        typeResponse.setRemark(coopLifeProspective.getRemark());
        typeResponse.setId(coopLifeProspective.getId());
        typeResponse.setModifiedBy(coopLifeProspective.getModifiedBy());
        typeResponse.setCreatedBy(coopLifeProspective.getCreatedBy());
        typeResponse.setBranchId(coopLifeProspective.getBranchId());
        typeResponse.setRegionId(coopLifeProspective.getRegionId());

        try {
           // typeResponse.setModifiedDateTime(df1.format(new Date()));
            typeResponse.setModifiedDateTime(df1.format(coopLifeProspective.getModifiedDateTime()));


            typeResponse.setCreatedDateTime(df1.format(coopLifeProspective.getCreatedDateTime()));
        }
        catch(NullPointerException e)
        {

        }
        return typeResponse;
    }
}