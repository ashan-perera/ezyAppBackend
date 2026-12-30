
package lk.jobs.repository;

import java.util.List;


import lk.jobs.entity.PerUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PerUserRepository extends JpaRepository<PerUser, Integer>, JpaSpecificationExecutor {
    List<PerUser> findByStatusOrderByPercode(String status);

    PerUser findByPercodeAndPw(String username, String password);
}
