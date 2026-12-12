package com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202421618.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.entities.MaterialSiloEntity;
import com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.repositories.MaterialSiloJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import java.util.*;

@Repository @RequiredArgsConstructor
public class MaterialSiloRepositoryAdapter implements MaterialSiloRepository {
    private final MaterialSiloJpaRepository repository;
    private MaterialSilo toDomain(MaterialSiloEntity e) {
        return new MaterialSilo(e.getId(),e.getSiloCode(),e.getLocationCode(),new MaterialQuantity(e.getAmount(),e.getUnit()),e.getActiveOrderId());
    }
    @Override public Optional<Snapshot> findById(Long id) { return repository.findById(id).map(e -> new Snapshot(toDomain(e),e.getVersion())); }
    @Override public List<MaterialSilo> findAll() { return repository.findAll().stream().map(this::toDomain).toList(); }
    @Override public long count() { return repository.count(); }
    @Override public void insert(MaterialSilo silo) {
        var e=new MaterialSiloEntity(); e.setSiloCode(silo.getSiloCode()); e.setLocationCode(silo.getLocationCode()); copyQuantity(silo,e); repository.save(e);
    }
    private void copyQuantity(MaterialSilo silo,MaterialSiloEntity e) {
        e.setAmount(silo.getAvailableQuantity().amount()); e.setUnit(silo.getAvailableQuantity().unit()); e.setActiveOrderId(silo.getActiveOrderId());
    }
    @Override public void update(Snapshot original) {
        var silo=original.silo();
        var e=repository.findById(silo.getId()).orElseThrow(() -> new ObjectOptimisticLockingFailureException(MaterialSiloEntity.class,silo.getId()));
        if (!Objects.equals(original.version(),e.getVersion())) throw new ObjectOptimisticLockingFailureException(MaterialSiloEntity.class,silo.getId());
        copyQuantity(silo,e);
        repository.saveAndFlush(e);
    }
}
