package lk.jobs.dto.request;


import lk.jobs.enums.Status;
import lombok.Data;

@Data
public class NewBusinessRequest {

private String newBusinessCode;

private String planName;

private String address;

private String dateOfBirth;

private String name;

private String nic;

private String mobileNo;

private String paymentType;
 private String category;
 private String bank;
 private Status status;
private String title;

private String checkNo;
 private String term;
 private String checkDate;
private Double paidAmount;
 private String createdBy;

 private String modifiedBy;
 }