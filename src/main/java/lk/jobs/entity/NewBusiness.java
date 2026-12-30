package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="NEW_BUSINESS")
@Data
public class NewBusiness  extends Base{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="NEW_BUSINESS_ID",nullable=false)
private Integer newBusinessId;

@Column(name="NEW_BUSINESS_CODE",length=45,nullable=false)
private String newBusinessCode;

@Column(name="PLAN_NAME",length=145,nullable=false)
private String planName;

@Column(length=245)
private String address;

@Column(name="DATE_OF_BIRTH",length=45)
private String dateOfBirth;

@Column(length=300)
private String name;

@Column(length=20)
private String nic;

@Column(name="MOBILE_NO",length=15)
private String mobileNo;

@Column(name="PAYMENT_TYPE",length=45,nullable=false)
private String paymentType;

@Column(length=245)
private String bank;

@Column(length=40)
private String title;
    @Column(length=40)
    private String term;
    @Column(length=70)
    private String category;


@Column(name="CHECK_NO",length=45)
private String checkNo;
    @Column(name="CHECK_DATE",length=45)
    private String checkDate;
@Column(name="PAID_AMOUNT",nullable=false)
private Double paidAmount;

}