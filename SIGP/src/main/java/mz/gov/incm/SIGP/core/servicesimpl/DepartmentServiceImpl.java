package mz.gov.incm.SIGP.core.servicesimpl;

import mz.gov.incm.SIGP.core.base.BaseServiceImpl;
import mz.gov.incm.SIGP.core.dto.DepartmentDTO;
import mz.gov.incm.SIGP.core.entities.Department;
import mz.gov.incm.SIGP.core.exception.ResourceNotFoundException;
import mz.gov.incm.SIGP.core.mapper.DepartmentMapper;
import mz.gov.incm.SIGP.core.repository.DepartmentRepository;
import mz.gov.incm.SIGP.core.services.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl
        extends BaseServiceImpl<Department, DepartmentDTO, Long>
        implements DepartmentService {

    private final DepartmentRepository repository;
    private final DepartmentMapper mapper;

    public DepartmentServiceImpl(DepartmentRepository repository,
                                 DepartmentMapper mapper) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    protected void setEntityId(Department entity, Long id) {
        entity.setDepartmentId(id);
    }

    @Override
    protected String getEntityName() {
        return "Department";
    }

    @Override
    public DepartmentDTO create(DepartmentDTO dto) {
        if (repository.existsByCode(dto.code())) {
            throw new RuntimeException("Department code already exists");
        }

        return super.create(dto);
    }

    @Override
    public List<DepartmentDTO> findAll() {
        return super.findAll();
    }

    @Override
    public DepartmentDTO findById(Long id) {
        return super.findById(id);
    }

    @Override
    public DepartmentDTO update(Long id, DepartmentDTO dto) {
        Department department = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        if (!department.getCode().equals(dto.code()) && repository.existsByCode(dto.code())) {
            throw new RuntimeException("Department code already exists");
        }

        setEntityId(department, id);
        department.setName(dto.name());
        department.setCode(dto.code());
        department.setActive(dto.active());

        Department updated = repository.save(department);

        return mapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        super.delete(id);
    }
}