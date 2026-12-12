package com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u202421618.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="material_silos") @Getter @Setter @NoArgsConstructor
public class MaterialSiloEntity extends AuditableAbstractPersistenceEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=9) private String siloCode;
    @Column(nullable=false) private String locationCode;
    @Column(nullable=false, precision=15, scale=2) private BigDecimal amount;
    @Column(nullable=false, length=3) private String unit;
    private Long activeOrderId;
    @Version private Long version;
}
