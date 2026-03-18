package mz.gov.incm.SIGP.core.mapper;

import mz.gov.incm.SIGP.core.base.BaseMapper;
import mz.gov.incm.SIGP.core.dto.UserDTO;
import mz.gov.incm.SIGP.core.entities.Department;
import mz.gov.incm.SIGP.core.entities.User;
import mz.gov.incm.SIGP.core.repository.DepartmentRepository;
import org.springframework.stereotype.Component;

@Component
public class UserMapper implements BaseMapper<User, UserDTO> {

    private final DepartmentRepository departmentRepository;

    public UserMapper(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public User toEntity(UserDTO dto) {

        if (dto == null) return null;

        User user = new User();

        user.setUserId(dto.id());
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(dto.password());
        user.setRole(dto.role());
        user.setActive(dto.active());

        if (dto.departmentId() != null) {
            Department dept = departmentRepository.findById(dto.departmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            user.setDepartment(dept);
        }

        return user;
    }

    @Override
    public UserDTO toDTO(User entity) {

        if (entity == null) return null;

        return new UserDTO(
                entity.getUserId(),
                entity.getName(),
                entity.getEmail(),
                null,
                entity.getRole(),
                entity.getDepartment() != null ? entity.getDepartment().getDepartmentId() : null,
                entity.getActive()
        );
    }
}