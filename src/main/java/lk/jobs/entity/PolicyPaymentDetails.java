package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name="POLICY_PAYMENT_DETAILS")
@Data
public class PolicyPaymentDetails  extends Base{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(nullable=false)
private Integer id;

@Column(length=45)
private String type;

@Column(name="PAYMENT",length=45,nullable=false)
private Double payment;

@Column(name="DUE_DATE")
@Temporal(TemporalType.DATE)
private Date dueDate;

@Column(name="PAID_DATE")
@Temporal(TemporalType.DATE)
private Date paidDate;

@Column(name="RECEIPT_NO",length=45,nullable=false,unique = true)
private String receiptNo;

@Column(length=45)
private String statusType;

@Column(length=15)
private String mobile;
@Column(length=15)
private String newMobile;
@Column(name="POLICY_NO",length=60,nullable=false)
private String policyNo;

@Column(length=20)
private String nic;

@Column(name="CUS_NAME",length=145)
private String cusName;

@Column(name="CUS_ADDRESS",length=245)
private String cusAddress;

@Column(name="RECEIPTS_CATEGORY",length=145)
private String receiptsCategory;

    @Column(name="PAYMENT_TYPE",length=45,nullable=false)
    private String paymentType;
    @Column(name="CHECK_NO",length=45)
    private String checkNo;
    @Column(name="CHECK_DATE",length=45)
    private String checkDate;
    @Column(length=245)
   private String bank;
    @Column(length=245)
    private String branch;
}