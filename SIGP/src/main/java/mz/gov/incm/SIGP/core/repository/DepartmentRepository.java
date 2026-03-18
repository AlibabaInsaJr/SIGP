package mz.gov.incm.SIGP.core.repository;

import mz.gov.incm.SIGP.core.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByCode(Integer code);

}