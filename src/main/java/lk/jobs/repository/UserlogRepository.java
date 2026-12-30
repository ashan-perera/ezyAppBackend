package lk.jobs.repository;

import lk.jobs.dto.response.UserlogResponse;
import lk.jobs.entity.Userlog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface UserlogRepository extends JpaRepository<Userlog, Integer>, JpaSpecificationExecutor {
    @Modifying
    @Query("delete Userlog A  WHERE A.id=?1")
    Integer delete(int id);

    Userlog findByUsernameAndPassword(String un, String pw);
}