package lk.jobs.dto.request;


import lombok.Data;

@Data
public class BankBranchDetailsUpdateRequest {

private Integer idbankBranchDetails;

private String bankCode;

private String branchCode;

private String branchName;

 }