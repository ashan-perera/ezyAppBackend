package lk.jobs.repository;

import lk.jobs.dto.response.SysUserTableResponse;
import lk.jobs.entity.SysUserTable;
import lk.jobs.enums.Deleted;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface SysUserTableRepository extends JpaRepository<SysUserTable,Integer> , JpaSpecificationExecutor {


    List<SysUserTable> findByIsDeleted(Deleted deleted);

    SysUserTable findByUsernameAndPassword(String username, String password);
}