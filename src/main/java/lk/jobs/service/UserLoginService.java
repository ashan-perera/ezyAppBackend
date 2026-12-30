package lk.jobs.service;


import lk.jobs.dto.response.UserLoginResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserLoginService {


    UserLoginResponse getById(String un, String pw);

    List<UserLoginResponse> getAll();

}