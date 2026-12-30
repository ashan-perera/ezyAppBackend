package lk.jobs.repository;

import lk.jobs.entity.MsgSend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MsgSendRepository  extends JpaRepository <MsgSend,Long>, JpaSpecificationExecutor {


}
