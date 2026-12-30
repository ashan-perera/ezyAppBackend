package lk.jobs.repository;

import lk.jobs.dto.response.PolicyPaymentDetailsResponse;
import lk.jobs.entity.PerUser;
import lk.jobs.entity.PolicyPaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface PolicyPaymentDetailsRepository extends JpaRepository<PolicyPaymentDetails,Integer> , JpaSpecificationExecutor {

    List<PolicyPaymentDetails> findByPolicyNo(String policyno);

    List<PolicyPaymentDetails> findByCreatedByOrderByCreatedDateTimeDesc(String createdBy);

    PolicyPaymentDetails findTopByOrderByReceiptNoDesc();
    List<PolicyPaymentDetails> findByCreatedByAndCreatedDateTimeBetweenOrderByCreatedDateTimeDesc(String CreateName,Date  fromDate, Date  toDate);



}