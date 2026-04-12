package mz.gov.incm.SIGP.core.servicesimpl;

import mz.gov.incm.SIGP.core.base.BaseServiceImpl;
import mz.gov.incm.SIGP.core.dto.UserDTO;
import mz.gov.incm.SIGP.core.entities.User;
import mz.gov.incm.SIGP.core.exception.ResourceNotFoundException;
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

    @Override
    protected String getEntityName() {
        return "User";
    }

    @Override
    public UserDTO create(UserDTO dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new RuntimeException("User email already exists");
        }

        return super.create(dto);
    }

    @Override
    public List<UserDTO> findAll() {
        return super.findAll();
    }

    @Override
    public UserDTO findById(Long id) {
        return super.findById(id);
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!user.getEmail().equals(dto.email()) && repository.existsByEmail(dto.email())) {
            throw new RuntimeException("User email already exists");
        }

        setEntityId(user, id);
        user.setName(dto.name());
        user.setEmail(dto.email());

        if (dto.password() != null && !dto.password().isBlank()) {
            user.setPassword(dto.password());
        }

        user.setRole(dto.role());
        user.setActive(dto.active());

        if (dto.departmentId() != null) {
            user.setDepartment(
                    departmentRepository.findById(dto.departmentId())
                            .orElseThrow(() -> new ResourceNotFoundException("Department not found"))
            );
        }

        User saved = repository.save(user);

        return mapper.toDTO(saved);
    }

    @Override
    public void delete(Long id) {
        super.delete(id);
    }
}