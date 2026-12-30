package lk.jobs.dto.response;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class PolicyDetailsResponse {

    private String PolicyNo;
    private String cusName;
    private String cusAddress;
    private String nic;
    private String mobileNo;
    private String coverType;
    private String title;
    private String location;
    private String polStatus;
    List<PolicyPaymentResponse> policyPaymentResponses = new ArrayList<>();
    private String maxduedate;
}
