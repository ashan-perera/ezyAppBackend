package lk.jobs.repository;

import lk.jobs.entity.BankDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface BankDetailsRepository extends JpaRepository<BankDetails,Integer> , JpaSpecificationExecutor {


  //  List<BankDetails> findByIsDeleted(Deleted deleted);


}