package lk.jobs.service.impl;

import io.dekorate.deps.javax.validation.constraints.Null;
import lk.jobs.dto.request.SysUserTableRequest;
import lk.jobs.dto.request.SysUserTableUpdateRequest;

import lk.jobs.dto.response.SysUserTableResponse;

import lk.jobs.entity.SysUserTable;
import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lk.jobs.repository.SysUserTableRepository;
import lk.jobs.service.SysUserTableService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysUserTableServiceImpl implements SysUserTableService {

    @Autowired
    private SysUserTableRepository sysUserTableRepository;

    @Autowired
    private BCryptPasswordEncoder bcryptEncoder;

    @Override
@Transactional
    public SysUserTableResponse save(SysUserTableRequest request) {

        SysUserTable sysUserTable=new SysUserTable();
sysUserTable.setId(request.getId());
sysUserTable.setCreatedBy(request.getCreatedBy());
sysUserTable.setCreatedDateTime(new Date());
sysUserTable.setInactiveReason(request.getInactiveReason());
sysUserTable.setIsDeleted(request.getIsDeleted());
sysUserTable.setModifiedBy(request.getCreatedBy());
sysUserTable.setModifiedDateTime(new Date());
//sysUserTable.setPassword(bcryptEncoder.encode(request.getPassword()));
sysUserTable.setPassword(MD5.cryptWithMD5(request.getPassword()));

sysUserTable.setStatus(request.getStatus());
sysUserTable.setUsername(request.getUsername().toUpperCase());
sysUserTable.setRegionId(request.getRegionId());
        sysUserTable.setBranchId(request.getBranchId());
        sysUserTable.setLevel(request.getLevel());
sysUserTable.setIsDeleted(Deleted.NO);
SysUserTable save=sysUserTableRepository.save(sysUserTable);

        return convert(save);
    }

    @Override
    @Transactional
    public SysUserTableResponse update(SysUserTableUpdateRequest request) {

SysUserTable sysUserTable = sysUserTableRepository.findById(request.getId()).orElse(null);
        if(sysUserTable==null){
            return null;
        }

sysUserTable.setId(request.getId());
sysUserTable.setId(request.getId());
//sysUserTable.setCreatedBy(request.getModifiedBy());
//sysUserTable.setCreatedDateTime(new Date());
sysUserTable.setInactiveReason(request.getInactiveReason());
sysUserTable.setIsDeleted(request.getIsDeleted());
sysUserTable.setModifiedBy(request.getModifiedBy());
sysUserTable.setModifiedDateTime(new Date());
sysUserTable.setPassword(MD5.cryptWithMD5(request.getPassword()));
sysUserTable.setStatus(request.getStatus());
sysUserTable.setUsername(request.getUsername().toUpperCase());
sysUserTable.setRegionId(request.getRegionId());
        sysUserTable.setBranchId(request.getBranchId());
        sysUserTable.setLevel(request.getLevel());
        SysUserTable updated=sysUserTableRepository.save(sysUserTable);

        return (convert(updated));
    }

    @Override
    public SysUserTableResponse getById(Integer id) {

       return sysUserTableRepository.findById(id).map(SysUserTableServiceImpl::convert).orElse(null);
    }

    @Override
    public List<SysUserTableResponse> getAll() {

        return  sysUserTableRepository.findByIsDeleted(Deleted.NO)
                .stream().map(SysUserTableServiceImpl::convert).collect(Collectors.toList());

    }

    @Override
    public SysUserTableResponse findByUsernameAndPassword(String username, String password) {
        //return sysUserTableRepository.findByUsernameAndPassword(username,password).map(SysUserTableServiceImpl::convert).orElse(null);
        //return sysUserTableRepository.findByUsernameAndPassword(username,password).map(SysUserTableServiceImpl::convert).orElse(null);
        SysUserTableResponse typeResponse = new SysUserTableResponse();

        //SysUserTable cc = sysUserTableRepository.findByUsernameAndPassword(username,MD5.cryptWithMD5(password));
        SysUserTable cc = sysUserTableRepository.findByUsernameAndPassword(username.toUpperCase(),(MD5.cryptWithMD5(password)));


        if(cc==null){
            return null ;
        }
else {
            typeResponse.setId(cc.getId());
            typeResponse.setUsername(cc.getUsername());
            typeResponse.setPassword(cc.getPassword());
            typeResponse.setRegionId(cc.getRegionId());
            typeResponse.setBranchId(cc.getBranchId());
            typeResponse.setLevel(cc.getLevel());
            typeResponse.setCreatedBy(cc.getModifiedBy());
            return typeResponse;
        }
    }


    @Override
    @Transactional
    public Integer delete(Integer id) {

SysUserTable got=sysUserTableRepository.findById(id).orElse(null);
        if(got==null){
            return 0;
        }
        got.setIsDeleted(Deleted.YES);
        sysUserTableRepository.save(got);

        return  1;
    }

private static SysUserTableResponse convert(SysUserTable sysUserTable){
    DateFormat df1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

        SysUserTableResponse typeResponse=new SysUserTableResponse();
typeResponse.setId(sysUserTable.getId());
typeResponse.setCreatedBy(sysUserTable.getCreatedBy());
typeResponse.setCreatedDateTime(df1.format(sysUserTable.getCreatedDateTime()));
typeResponse.setInactiveReason(sysUserTable.getInactiveReason());
typeResponse.setIsDeleted(Deleted.NO);
typeResponse.setModifiedBy(sysUserTable.getModifiedBy());
typeResponse.setModifiedDateTime(df1.format(sysUserTable.getModifiedDateTime()));
typeResponse.setPassword(sysUserTable.getPassword());
typeResponse.setStatus(sysUserTable.getStatus());
typeResponse.setUsername(sysUserTable.getUsername());
typeResponse.setRegionId(sysUserTable.getRegionId());
    typeResponse.setBranchId(sysUserTable.getBranchId());
    typeResponse.setLevel(sysUserTable.getLevel());

return typeResponse;
    }
}