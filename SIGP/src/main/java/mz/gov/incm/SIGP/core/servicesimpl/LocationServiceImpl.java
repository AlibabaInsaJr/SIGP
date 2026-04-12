package mz.gov.incm.SIGP.core.servicesimpl;

import mz.gov.incm.SIGP.core.base.BaseServiceImpl;
import mz.gov.incm.SIGP.core.dto.LocationDTO;
import mz.gov.incm.SIGP.core.entities.Department;
import mz.gov.incm.SIGP.core.entities.Location;
import mz.gov.incm.SIGP.core.exception.ResourceNotFoundException;
import mz.gov.incm.SIGP.core.mapper.LocationMapper;
import mz.gov.incm.SIGP.core.repository.DepartmentRepository;
import mz.gov.incm.SIGP.core.repository.LocationRepository;
import mz.gov.incm.SIGP.core.services.LocationService;
import org.springframework.stereotype.Service;

@Service
public class LocationServiceImpl
        extends BaseServiceImpl<Location, LocationDTO, Long>
        implements LocationService {

    private final LocationRepository repository;
    private final DepartmentRepository departmentRepository;
    private final LocationMapper mapper;

    public LocationServiceImpl(LocationRepository repository,
                               LocationMapper mapper,
                               DepartmentRepository departmentRepository) {
        super(repository, mapper);
        this.repository = repository;
        this.mapper = mapper;
        this.departmentRepository = departmentRepository;
    }

    @Override
    protected void setEntityId(Location entity, Long id) {
        entity.setLocationId(id);
    }

    @Override
    protected String getEntityName() {
        return "Location";
    }

    @Override
    public LocationDTO create(LocationDTO dto) {
        if (repository.existsByCode(dto.code())) {
            throw new RuntimeException("Location code already exists");
        }

        return super.create(dto);
    }

    @Override
    public LocationDTO update(Long id, LocationDTO dto) {
        Location location = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found"));

        if (!location.getCode().equals(dto.code()) && repository.existsByCode(dto.code())) {
            throw new RuntimeException("Location code already exists");
        }

        setEntityId(location, id);
        location.setName(dto.name());
        location.setCode(dto.code());
        location.setActive(dto.active());

        if (dto.departmentId() != null) {
            Department department = departmentRepository.findById(dto.departmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

            location.setDepartment(department);
        }

        Location updated = repository.save(location);

        return mapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        super.delete(id);
    }
}