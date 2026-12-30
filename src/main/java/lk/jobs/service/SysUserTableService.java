package lk.jobs.service;

import lk.jobs.dto.request.SysUserTableRequest;
import lk.jobs.dto.request.SysUserTableUpdateRequest;
import lk.jobs.dto.response.SysUserTableResponse;
import lk.jobs.entity.SysUserTable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SysUserTableService {

    SysUserTableResponse save(SysUserTableRequest request);

    SysUserTableResponse update(SysUserTableUpdateRequest request);

    SysUserTableResponse getById(Integer id);

    List<SysUserTableResponse> getAll();

    SysUserTableResponse findByUsernameAndPassword(String username, String password);

    Integer delete(Integer id);
}