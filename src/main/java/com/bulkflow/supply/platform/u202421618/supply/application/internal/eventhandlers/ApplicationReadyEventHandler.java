package com.bulkflow.supply.platform.u202421618.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u202421618.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Component @RequiredArgsConstructor
public class ApplicationReadyEventHandler {
    private final MaterialSiloRepository repository;
    @EventListener @Transactional
    public void on(ApplicationReadyEvent event) {
        if (repository.count()!=0) return;
        seed("BF-530001","PLT01","18000","KG");
        seed("BF-530002","PLT02","62.5","TON");
        seed("BF-530003","PLT03","0","KG");
        seed("BF-530004","PLT04","8750.25","KG");
    }
    private void seed(String code,String location,String amount,String unit) {
        repository.insert(new MaterialSilo(null,code,location,new MaterialQuantity(new BigDecimal(amount),unit),null));
    }
}
