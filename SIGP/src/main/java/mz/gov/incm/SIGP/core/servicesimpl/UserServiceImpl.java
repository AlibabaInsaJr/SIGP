package mz.gov.incm.SIGP.core.servicesimpl;

import mz.gov.incm.SIGP.core.base.BaseServiceImpl;
import mz.gov.incm.SIGP.core.dto.UserDTO;
import mz.gov.incm.SIGP.core.entities.User;
import mz.gov.incm.SIGP.core.mapper.UserMapper;
import mz.gov.incm.SIGP.core.repository.DepartmentRepository;
import mz.gov.incm.SIGP.core.repository.UserRepository;
import mz.gov.incm.SIGP.core.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends BaseServiceImpl<User, UserDTO, Long>
        implements UserService {

    private final UserRepository repository;
    private final UserMapper mapper;
    private final DepartmentRepository departmentRepository;

    public UserServiceImpl(UserRepository repository,
                           UserMapper mapper,
                           DepartmentRepository departmentRepository) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
        this.departmentRepository = departmentRepository;
    }

    @Override
    protected void setEntityId(User entity, Long id) {
        entity.setUserId(id);
    }

    // 🔥 CREATE
    @Override
    public UserDTO create(UserDTO dto) {
        return super.create(dto);
    }

    // 🔥 FIND ALL
    @Override
    public List<UserDTO> findAll() {
        return super.findAll();
    }

    // 🔥 FIND BY ID
    @Override
    public UserDTO findById(Long id) {
        return super.findById(id);
    }

    // 🔥 UPDATE (CORRIGIDO)
    @Override
    public UserDTO update(Long id, UserDTO dto) {

        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(dto.name());
        user.setEmail(dto.email());

        if (dto.password() != null) {
            user.setPassword(dto.password());
        }

        user.setRole(dto.role());
        user.setActive(dto.active());

        if (dto.departmentId() != null) {
            user.setDepartment(
                    departmentRepository.findById(dto.departmentId())
                            .orElseThrow(() -> new RuntimeException("Department not found"))
            );
        }

        User saved = repository.save(user);

        return mapper.toDTO(saved);
    }

    // 🔥 DELETE
    @Override
    public void delete(Long id) {
        super.delete(id);
    }
}