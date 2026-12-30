package lk.jobs.dto.response;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.exolab.castor.types.DateTime;

import java.time.LocalDateTime;
import java.util.Date;


@Data
public class PolicyPaymentDetailsResponse {

private Integer id;

private String type;

private Double payment;

private Date dueDate;

private Date paidDate;

private String receiptNo;

private String statusType;

private String mobile;
 private String newMobile;
 private String receiptsCategory;

 private String paymentType;
 private String checkNo;
private String checkDate;
private String bank;
 private String branch;

private String policyNo;

private String nic;

private String cusName;

private String cusAddress;

 private String createdBy;
 @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
 private LocalDateTime createdDateTime;
 //private String createdDateTime;
 
 private String modifiedBy;
 
 private String modifiedDateTime;
 


 }