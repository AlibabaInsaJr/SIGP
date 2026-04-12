package mz.gov.incm.SIGP.core.base;

import mz.gov.incm.SIGP.core.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.stream.Collectors;

public abstract class BaseServiceImpl<E, D, ID> {

    protected final JpaRepository<E, ID> repository;
    protected final BaseMapper<E, D> mapper;

    protected BaseServiceImpl(JpaRepository<E, ID> repository,
                              BaseMapper<E, D> mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    protected abstract void setEntityId(E entity, ID id);

    protected abstract String getEntityName();

    public D create(D dto) {
        E entity = mapper.toEntity(dto);
        E saved = repository.save(entity);
        return mapper.toDTO(saved);
    }

    public List<D> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public D findById(ID id) {
        E entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName() + " not found"));
        return mapper.toDTO(entity);
    }

    public void delete(ID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(getEntityName() + " not found");
        }

        repository.deleteById(id);
    }
}