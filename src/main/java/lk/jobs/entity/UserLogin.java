package lk.jobs.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;


@Entity
@Table(name = "USER_LOGIN")
@Data

public class UserLogin extends BaseEntity {


@Column(name="SFC_CODE",length=15,nullable=false)
private String sfcCode;

@Column(length=20)
private String username;

@Column(name="FULL_NAME",length=100)
private String fullName;

@Column(length=100)
private String password;

@Column(name="SFC_BRN_CODE",length=10)
private String sfcBrnCode;

@Column(name="SFC_LEVEL")
private Integer sfcLevel;

@Column(name="SLC_BRN_DESC",length=60)
private String slcBrnDesc;

@Column(length=45)
private String division;

@Column(name="USER_ACTIVE",length=2)
private String userActive;

@Column(name="PASSWORD_CHG_ATTP",nullable=false)
private Integer passwordChgAttp = 0;



}