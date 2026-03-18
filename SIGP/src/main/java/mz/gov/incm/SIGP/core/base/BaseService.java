package mz.gov.incm.SIGP.core.base;

import java.util.List;

public interface BaseService<D, ID> {

    D create(D dto);

    List<D> findAll();

    D findById(ID id);

    D update(ID id, D dto);

    void delete(ID id);

}