package mz.gov.incm.SIGP.core.mapper;

import mz.gov.incm.SIGP.core.base.BaseMapper;
import mz.gov.incm.SIGP.core.dto.DepartmentDTO;
import mz.gov.incm.SIGP.core.entities.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper implements BaseMapper<Department, DepartmentDTO> {

    @Override
    public DepartmentDTO toDTO(Department department) {

        return new DepartmentDTO(
                department.getDepartmentId(),
                department.getName(),
                department.getCode(),
                department.getActive()
        );
    }

    @Override
    public Department toEntity(DepartmentDTO dto) {

        Department department = new Department();

        department.setDepartmentId(dto.id());
        department.setName(dto.name());
        department.setCode(dto.code());
        department.setActive(dto.active());

        return department;
    }
}