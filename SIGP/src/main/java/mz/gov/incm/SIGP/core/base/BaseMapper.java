package mz.gov.incm.SIGP.core.base;

public interface BaseMapper<E, D> {

    D toDTO(E entity);

    E toEntity(D dto);

}