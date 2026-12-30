package lk.jobs.service;

import lk.jobs.dto.request.CoopLifeProspectiveRequest;
import lk.jobs.dto.request.CoopLifeProspectiveUpdateRequest;
import lk.jobs.dto.response.CoopLifeProspectiveResponse;
import lk.jobs.entity.CoopLifeProspective;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public interface CoopLifeProspectiveService {

    CoopLifeProspectiveResponse save(CoopLifeProspectiveRequest request);

    CoopLifeProspectiveResponse update(CoopLifeProspectiveUpdateRequest request);

    CoopLifeProspectiveResponse getById(String id);

    List<CoopLifeProspectiveResponse> getAll();
    List<CoopLifeProspectiveResponse> findByBranchIdOrderByCreatedDateTimeDesc(String  branchId);
    List<CoopLifeProspectiveResponse> findByRegionIdOrderByCreatedDateTimeDesc(String  regionId);
    List<CoopLifeProspectiveResponse> findByBranchIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String  branchId, String from, String to);
    List<CoopLifeProspectiveResponse> findByRegionIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String  regionId,String from,String to);
    List<CoopLifeProspectiveResponse> findByCreatedByOrderByCreatedDateTimeDesc(String  createdby);


   // Integer delete(Integer id);
}