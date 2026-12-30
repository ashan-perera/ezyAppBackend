package lk.jobs.dto.request;

import lombok.Data;

import javax.persistence.Column;

@Data
public class OtpRequest {

    private String epf;
    private String dates;
    private String mobile;



}
