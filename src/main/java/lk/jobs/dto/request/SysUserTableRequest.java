package lk.jobs.dto.request;


import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lombok.Data;

import javax.persistence.Column;

@Data
public class SysUserTableRequest {

private Integer id;

private String createdBy;

private String inactiveReason;

private Deleted isDeleted;

private String password;

private Status status;

private String username;

private String regionId;


 private String branchId;


 private Integer level;
 }