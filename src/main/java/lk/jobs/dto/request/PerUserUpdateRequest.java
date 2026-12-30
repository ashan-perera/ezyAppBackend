//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package lk.jobs.dto.request;

import lk.jobs.enums.Status;
import lombok.Data;

@Data
public class PerUserUpdateRequest {
    private Integer id;
    private String bucode;
    private String percode;
    private String name;
    private String soflevelcode;
    private String sotdesc;
    private String branch;
    private String contactno;
    private String overrider;
    private String address;
    private String brId;
    private String regonid;
    private String zoneid;
    private String pw;
    private Status status;

}
