package lk.jobs.dto.request;


import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lombok.Data;

@Data
public class CoopLifeProspectiveUpdateRequest {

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
private String modifyedBy;
 private String statusType;
private Integer monthlyIncome;
 //private Deleted isDeleted;
private Integer monthlyExpences;

private String remark;
 private String branchId;
 private String regionId;

 }