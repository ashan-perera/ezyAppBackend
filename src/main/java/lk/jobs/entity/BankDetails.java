package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="BANK_DETAILS")
@Data
public class BankDetails  extends Base{



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


@Column(name="IDBANK_DETAILS",nullable=false)
private Integer idbankDetails;

@Column(name="BANK_NAME",length=100,nullable=false)
private String bankName;

@Column(name="BANK_CODE",length=45,nullable=false)
private String bankCode;

@Column(name="BRANCH_CODE",length=45)
private String branchCode;

}