package lk.jobs.repository;

import lk.jobs.entity.BankBranchDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface BankBranchDetailsRepository extends JpaRepository<BankBranchDetails,Integer> , JpaSpecificationExecutor {


  //  List<BankBranchDetails> findByIsDeleted(Deleted deleted);


}