package lk.jobs.service;

import lk.jobs.dto.request.UserlogRequest;
import lk.jobs.dto.request.UserlogUpdateRequest;
import lk.jobs.dto.response.UserlogResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserlogService {

    UserlogResponse save(UserlogRequest request);

    UserlogResponse update(UserlogUpdateRequest request);

    UserlogResponse getById(Integer id);

    UserlogResponse getByunpw(String un, String pw);

    List<UserlogResponse> getAll();

    Integer delete(Integer id);


}