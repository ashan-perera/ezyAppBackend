package lk.jobs.dto.response;

import lombok.Data;

@Data
public class PolicyPaymentResponse {
    private String type;
    private Double payment;
    private String dueDate;
    private String paidDate;
    private String receiptNo;
    private String status;
}
