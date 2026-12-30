package lk.jobs.dto.response;


import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lombok.Data;
import java.util.Date;


@Data
public class CoopLifeProspectiveResponse {

private String id;

private String name;

private String nic;

private String address;

private String mobile;

//private Status status;

//private String familyDetails;

private String typeOfInsurance;

private String presentInsurer;

//private String presentInsuDetails;

 private Integer spouseAge;
 private Integer noOfFamilyMembers;
 private Integer noOfChild;
 private String statusType;
//private String paymentMethod;

private Integer monthlyIncome;

private Integer monthlyExpences;

private String remark;

 private String createdBy;
 
 private String createdDateTime;
 
 private String modifiedBy;
 
 private String modifiedDateTime;
 //private Deleted isDeleted;
 private String branchId;
 private String regionId;

 }