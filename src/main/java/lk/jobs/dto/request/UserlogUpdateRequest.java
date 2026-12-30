package lk.jobs.dto.request;


import lombok.Data;

@Data
public class UserlogUpdateRequest {

    private Integer id;

    private String insertDate;

    private String insertUser;

    private Integer level;

    private String name;

    private String password;

    private String type;

    private String username;

}