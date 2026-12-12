package com.bulkflow.supply.platform.u202421618.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u202421618.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.valueobjects.DispatchStatus;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="dispatch_orders") @Getter @Setter @NoArgsConstructor
public class DispatchOrderEntity extends AuditableAbstractPersistenceEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private Long siloId;
    @Column(nullable=false, length=6) private String productionLineCode;
    @Column(nullable=false, precision=15, scale=2) private BigDecimal amount;
    @Column(nullable=false, length=3) private String unit;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private DispatchStatus dispatchStatus;
    @Column(nullable=false) private LocalDateTime requestedAt;
}
