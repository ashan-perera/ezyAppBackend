package lk.jobs.dto.response;


import lk.jobs.enums.Deleted;
import lk.jobs.enums.Status;
import lombok.Data;
import java.util.Date;


@Data
public class SysUserTableResponse {

private Integer id;

private String createdBy;

private String createdDateTime;

private String inactiveReason;

private Deleted isDeleted;

private String modifiedBy;

private String modifiedDateTime;

private String password;

private Status status;

private String username;

private String regionId;
 private String branchId;
 private Integer level;


 }