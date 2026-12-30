package lk.jobs.repository;

import lk.jobs.entity.NewBusiness;
import lk.jobs.entity.PolicyPaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface NewBusinessRepository extends JpaRepository<NewBusiness,Integer> , JpaSpecificationExecutor {


 //   List<NewBusiness> findByIsDeleted(Deleted deleted);

    NewBusiness findTopByOrderByNewBusinessCodeDesc();

}