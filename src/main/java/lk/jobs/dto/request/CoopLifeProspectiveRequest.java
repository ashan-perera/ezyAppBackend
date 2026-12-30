package lk.jobs.dto.request;


import lk.jobs.enums.Deleted;
import lombok.Data;

import javax.persistence.Column;

@Data
public class CoopLifeProspectiveRequest {

private String name;

private String nic;

private String address;

private String mobile;

private String createdBy;

//private String familyDetails;

private String typeOfInsurance;

private String presentInsurer;

//private String presentInsuDetails;
private String statusType;

 //private Deleted isDeleted;

 private Integer spouseAge;
 private Integer noOfFamilyMembers;
 private Integer noOfChild;

//private String paymentMethod;

private Integer monthlyIncome;

private Integer monthlyExpences;

private String remark;
 private String branchId;
 private String regionId;

 }