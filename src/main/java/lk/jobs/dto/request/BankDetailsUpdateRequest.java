package lk.jobs.dto.request;


import lombok.Data;

@Data
public class BankDetailsUpdateRequest {

private Integer idbankDetails;

private String bankName;

private String bankCode;

private String branchCode;

 }