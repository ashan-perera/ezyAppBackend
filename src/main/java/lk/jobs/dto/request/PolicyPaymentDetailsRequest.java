package lk.jobs.dto.request;


import lk.jobs.enums.Status;
import lombok.Data;

import javax.persistence.Column;
import java.util.Date;

@Data
public class PolicyPaymentDetailsRequest {

private String type;

private Double payment;

private Date dueDate;

private Date paidDate;

private String receiptNo;
 private String receiptsCategory;
private String statusType;

 private String paymentType;
 private String checkNo;
 private String checkDate;
 private String bank;
 private String branch;

private String mobile;
 private String newMobile;

private String policyNo;

private String nic;

private String cusName;

private String cusAddress;
 private Status status;
 private String createdBy;

 private String modifiedBy;
 }