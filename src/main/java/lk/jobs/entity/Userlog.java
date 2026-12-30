package lk.jobs.entity;

import lombok.Data;
import org.hibernate.annotations.ColumnDefault;


import javax.persistence.*;
import java.util.Date;
import java.util.Optional;


@Entity
@Table(name = "USERLOG")
@Data
public class Userlog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer id;

    @Column(name = "INSERT_DATE", length = 145)
    private String insertDate;

    @Column(name = "INSERT_USER", length = 345)
    private String insertUser;

    @Column(nullable = false)
    private Integer level;

    @Column(length = 345, nullable = false)
    private String name;

    @Column(length = 445, nullable = false)
    private String password;

    @Column(length = 45)
    private String type;

    @Column(length = 345, nullable = false)
    private String username;


}