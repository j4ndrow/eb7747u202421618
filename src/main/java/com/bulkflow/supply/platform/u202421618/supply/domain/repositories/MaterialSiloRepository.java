package com.bulkflow.supply.platform.u202421618.supply.domain.repositories;

import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.MaterialSilo;
import java.util.List;
import java.util.Optional;
public interface MaterialSiloRepository {
    record Snapshot(MaterialSilo silo, Long version) {}
    Optional<Snapshot> findById(Long id);
    List<MaterialSilo> findAll();
    long count();
    void insert(MaterialSilo silo);
    void update(Snapshot original);
}
