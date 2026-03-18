package mz.gov.incm.SIGP.core.mapper;

import mz.gov.incm.SIGP.core.base.BaseMapper;
import mz.gov.incm.SIGP.core.dto.LocationDTO;
import mz.gov.incm.SIGP.core.entities.Department;
import mz.gov.incm.SIGP.core.entities.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationMapper implements BaseMapper<Location, LocationDTO> {

    @Override
    public LocationDTO toDTO(Location location) {

        Long departmentId = null;

        if (location.getDepartment() != null) {
            departmentId = location.getDepartment().getDepartmentId();
        }

        return new LocationDTO(
                location.getLocationId(),
                location.getName(),
                location.getCode(),
                location.getActive(),
                departmentId
        );
    }

    @Override
    public Location toEntity(LocationDTO dto) {

        Location location = new Location();

        location.setLocationId(dto.id());
        location.setName(dto.name());
        location.setCode(dto.code());
        location.setActive(dto.active());

        if (dto.departmentId() != null) {
            Department department = new Department();
            department.setDepartmentId(dto.departmentId());
            location.setDepartment(department);
        }

        return location;
    }
}