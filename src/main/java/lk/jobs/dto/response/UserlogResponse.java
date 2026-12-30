package lk.jobs.dto.response;


import lombok.Data;

import java.util.Date;


@Data
public class UserlogResponse {
    private Integer id;
    private String insertDate;
    private String insertUser;
    private Integer level;
    private String name;
    private String password;
    private String type;
    private String username;

}