package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="SYS_USER_TABLE")
@Data
public class SysUserTable  extends Base {

@Id
@Column(length=255,nullable=false)
private Integer id;

//@Column(name="CREATED_BY",length=255)
//private String createdBy;

//@Column(name="CREATED_DATE_TIME", nullable=false)
//	@Temporal(TemporalType.TIMESTAMP)
//	private Date createdDateTime;

@Column(name="INACTIVE_REASON",length=100)
private String inactiveReason;



//@Column(name="MODIFIED_BY",length=255)
//private String modifiedBy;

//@Column(name="MODIFIED_DATE_TIME", nullable=false)
	//@Temporal(TemporalType.TIMESTAMP)
	//private Date modifiedDateTime;

@Column(length=255)
private String password;

//@Column(nullable=false)
//private Integer status = 1;

@Column(length=255)
private String username;

@Column(name="REGION_ID")
private String regionId;

    @Column(name="BRANCH_ID")
    private String branchId;

    @Column(length=5)
    private Integer level;
}