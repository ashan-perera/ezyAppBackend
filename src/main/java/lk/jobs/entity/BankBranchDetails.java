package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="BANK_BRANCH_DETAILS")
@Data
public class BankBranchDetails  extends Base{


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)


@Column(name="IDBANK_BRANCH_DETAILS",nullable=false)
private Integer idbankBranchDetails;

@Column(name="BANK_CODE",length=45,nullable=false)
private String bankCode;

@Column(name="BRANCH_CODE",length=45,nullable=false)
private String branchCode;

@Column(name="BRANCH_NAME",length=100)
private String branchName;

}