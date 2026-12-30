package lk.jobs.service.impl;

import lk.jobs.dto.request.UserlogRequest;
import lk.jobs.dto.request.UserlogUpdateRequest;
import lk.jobs.dto.response.UserlogResponse;
import lk.jobs.entity.Userlog;
import lk.jobs.repository.UserlogRepository;
import lk.jobs.service.UserlogService;
//import lk.utils.ConvertUtils;
//import lk.enums.Deleted;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserlogServiceImpl implements UserlogService {

    @Autowired
    private UserlogRepository userlogRepository;

    @Override
    @Transactional
    public UserlogResponse save(UserlogRequest request) {

        Userlog  userlog = new Userlog();
        userlog.setInsertDate(request.getInsertDate());
        userlog.setInsertUser(request.getInsertUser());
        userlog.setLevel(request.getLevel());
        userlog.setName(request.getName());
        userlog.setPassword(request.getPassword());
        userlog.setType(request.getType());
        userlog.setUsername(request.getUsername());
//userlog.setIsDeleted(Deleted.NO);
        Userlog save = userlogRepository.save(userlog);

        return convert(save);
    }

    @Override
    @Transactional
    public UserlogResponse update(UserlogUpdateRequest request) {

        Userlog   userlog = userlogRepository.findById(request.getId()).orElse(null);
        if (userlog == null) {
            return null;
        }

        userlog.setId(request.getId());
        userlog.setId(request.getId());
        userlog.setInsertDate(request.getInsertDate());
        userlog.setInsertUser(request.getInsertUser());
        userlog.setLevel(request.getLevel());
        userlog.setName(request.getName());
        userlog.setPassword(request.getPassword());
        userlog.setType(request.getType());
        userlog.setUsername(request.getUsername());
        Userlog updated = userlogRepository.save(userlog);
        return (convert(updated));

    }

    @Override
    public UserlogResponse getById(Integer id) {

        return userlogRepository.findById(id).map(UserlogServiceImpl::convert).orElse(null);
    }

    @Override
    public UserlogResponse getByunpw(String un, String pw) {
        Userlog pe = userlogRepository.findByUsernameAndPassword(un, pw);

        UserlogResponse ress = new UserlogResponse();
        ress.setId(pe.getId());
        ress.setName(pe.getName());
        ress.setUsername(pe.getUsername());
        ress.setPassword(pe.getPassword());
        ress.setType(pe.getType());


        return ress;
    }

    @Override
    public List<UserlogResponse> getAll() {

        return userlogRepository.findAll()
                .stream().map(UserlogServiceImpl::convert).collect(Collectors.toList());

    }


    @Override
    @Transactional
    public Integer delete(Integer id) {

        int got = userlogRepository.delete(id);
        return got;
    }

    private static UserlogResponse convert(Userlog userlog) {

        UserlogResponse typeResponse = new UserlogResponse();
        typeResponse.setId(userlog.getId());
        typeResponse.setInsertDate(userlog.getInsertDate());
        typeResponse.setInsertUser(userlog.getInsertUser());
        typeResponse.setLevel(userlog.getLevel());
        typeResponse.setName(userlog.getName());
        typeResponse.setPassword(userlog.getPassword());
        typeResponse.setType(userlog.getType());
        typeResponse.setUsername(userlog.getUsername());
        typeResponse.setId(userlog.getId());
        //typeResponse.setCreatedBy(userlog.getCreatedBy());
        //typeResponse.setCreatedDateTime(ConvertUtils.convertDateToStr(userlog.getCreatedDateTime()));
        //typeResponse.setModifiedBy(userlog.getModifiedBy());
        //typeResponse.setModifiedDateTime(ConvertUtils.convertDateToStr(userlog.getModifiedDateTime()));
        //typeResponse.setIsDeleted(userlog.getIsDeleted());

        return typeResponse;
    }
}