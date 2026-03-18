package mz.gov.incm.SIGP.core.repository;

import mz.gov.incm.SIGP.core.entities.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {

    boolean existsByCode(Integer code);

}