package lk.jobs.dto.response;


import lombok.Data;


@Data
public class UserLoginResponse {

private String sfcCode;

private String username;

private String fullName;

private String password;

private String sfcBrnCode;

private Integer sfcLevel;

private String slcBrnDesc;

private String division;

private String userActive;

private Integer passwordChgAttp;


 


 }