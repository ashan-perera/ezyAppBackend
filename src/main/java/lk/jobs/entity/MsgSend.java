package lk.jobs.entity;

import lombok.Data;

import javax.persistence.*;

@Entity(name="MsgSend")
@Table(name="MsgSend")
@Data
public class MsgSend {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id",unique=true, nullable=false)
    private Long id;

    @Column(name="epf",length=45)
    private String epf;

    @Column(name="dates",length=100)
    private String dates;
    @Column(name="mobile",length=15)
    private String mobile;


}
