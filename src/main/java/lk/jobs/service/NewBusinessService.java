package lk.jobs.service;

import lk.jobs.dto.request.NewBusinessRequest;
import lk.jobs.dto.request.NewBusinessUpdateRequest;
import lk.jobs.dto.response.NewBusinessResponse;
import lk.jobs.entity.NewBusiness;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface NewBusinessService {

    NewBusinessResponse save(NewBusinessRequest request);

    NewBusinessResponse update(NewBusinessUpdateRequest request);

    NewBusinessResponse getById(Integer id);

    List<NewBusinessResponse> getAll();
    NewBusiness findTopByOrderBynewBusinessCodeDesc();


    Integer delete(Integer id);
}