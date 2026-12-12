package com.bulkflow.supply.platform.u202421618.shared.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditableAbstractPersistenceEntity {
    @CreatedDate @Column(nullable=false, updatable=false) private LocalDateTime createdAt;
    @LastModifiedDate @Column(nullable=false) private LocalDateTime updatedAt;
}
