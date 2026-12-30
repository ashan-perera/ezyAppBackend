package lk.jobs.service;

import lk.jobs.dto.request.PerUserRequest;
import lk.jobs.dto.request.PerUserUpdateRequest;
import lk.jobs.dto.response.PerUserResponse;

import java.io.File;
import java.util.List;

public interface PerUserService {
    PerUserResponse save(PerUserRequest request);

    PerUserResponse update(PerUserUpdateRequest request);

    PerUserResponse getById(Integer id);

    List<PerUserResponse> getAll();

    PerUserResponse findByPercodeAndPw(String username, String password);
    File versionUpdateAssApp();

}
