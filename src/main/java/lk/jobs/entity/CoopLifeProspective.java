package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="COOP_LIFE_PROSPECTIVE")
@Data
public class CoopLifeProspective extends BaseEntity  {

//@Id
//@GeneratedValue(strategy = GenerationType.IDENTITY)
//@Column(nullable=false)
//private Integer id;

@Column(length=450)
private String name;

@Column(length=45)
private String nic;

@Column(length=450)
private String address;

@Column(length=15)
private String mobile;

@Column(length=45)
private String statusType;

//@Column(name="FAMILY_DETAILS",length=45)
//private String familyDetails;

@Column(name="TYPE_OF_INSURANCE",length=450)
private String typeOfInsurance;

@Column(name="PRESENT_INSURER",length=450)
private String presentInsurer;

//@Column(name="PRESENT_INSU_DETAILS",length=450)
//private String presentInsuDetails;

//@Column(name="SUM_INSURED",length=30)
//private Integer sumInsured;

//@Column(length=30)
//private Integer premium;
@Column(length=4)
private Integer spouseAge;
@Column(length=4)
private Integer noOfFamilyMembers;
@Column(length=3)
private Integer noOfChild;

//@Column(name="PAYMENT_METHOD",length=45)
//private String paymentMethod;

@Column(name="MONTHLY_INCOME",length=30)
private Integer monthlyIncome;

@Column(name="MONTHLY_EXPENCES",length=30)
private Integer monthlyExpences;

@Column(length=450)
private String remark;

@Column(name="BRANCH_ID")
private String branchId;

@Column(name="REGION_ID")
private String regionId;

}