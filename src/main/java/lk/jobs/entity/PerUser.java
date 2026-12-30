//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package lk.jobs.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(
        name = "PER_USER"
)
@Data
public class PerUser  extends Base {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    @Column(
            nullable = false
    )
    private Integer id;
    @Column(
            length = 100
    )
    private String bucode;
    @Column(
            length = 100
    )
    private String percode;
    @Column(
            length = 245
    )
    private String name;
    @Column(
            length = 10
    )
    private String soflevelcode;
    @Column(
            length = 200
    )
    private String sotdesc;
    @Column(
            length = 200
    )
    private String branch;
    @Column(
            length = 45
    )
    private String contactno;
    @Column(
            length = 145
    )
    private String overrider;
    @Column(
            length = 445
    )
    private String address;
    @Column(
            name = "BR_ID",
            length = 45
    )
    private String brId;
    @Column(
            length = 45
    )
    private String regonid;
    @Column(
            length = 45
    )
    private String zoneid;
    @Column(
            length = 345
    )
    private String pw;
   // @Column(
     //       length = 45
  //  )
   // private String status;

}
