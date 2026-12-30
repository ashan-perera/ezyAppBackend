package lk.jobs.repository;

import lk.jobs.entity.CoopLifeProspective;
import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.TemporalType;
import java.util.Date;
import java.util.List;

public interface CoopLifeProspectiveRepository extends JpaRepository<CoopLifeProspective,String> , JpaSpecificationExecutor {


    //List<CoopLifeProspective> findByIsDeleted(Deleted deleted);
    List<CoopLifeProspective> findByBranchIdOrderByCreatedDateTimeDesc(String  branchId);
    List<CoopLifeProspective> findByRegionIdOrderByCreatedDateTimeDesc(String  regionId);
    List<CoopLifeProspective> findByCreatedByOrderByCreatedDateTimeDesc(String  createdby);

    // List<CoopLifeProspective> findByBranchIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String  branchId,Date from,Date to);
    //List<CoopLifeProspective> findByRegionIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String  regionId,Date from,Date to);
    @Transactional
    @Query("from CoopLifeProspective a where a.branchId=?1 and a.createdDateTime between ?2 and ?3")
    List<CoopLifeProspective> findByBranchIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String branchId,@Temporal(TemporalType.DATE) Date start, @Temporal(TemporalType.DATE) Date end);

    @Transactional
    @Query("from CoopLifeProspective a where a.regionId=?1 and a.createdDateTime between ?2 and ?3")
    List<CoopLifeProspective> findByRegionIdAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String regionId,@Temporal(TemporalType.DATE) Date start, @Temporal(TemporalType.DATE) Date end);

}