package com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.u202421618.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202421618.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202421618.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import java.time.LocalDateTime;
import java.time.format.*;
import java.util.Locale;

public final class CreateDispatchOrderCommandFromResourceAssembler {
    private CreateDispatchOrderCommandFromResourceAssembler() {}
    public static final DateTimeFormatter DATE_FORMAT=DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss",Locale.ROOT).withResolverStyle(ResolverStyle.STRICT);
    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource r) {
        if (r.requestedAt()==null || !r.requestedAt().matches("[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}")) throw new IllegalArgumentException("request.invalid");
        return new CreateDispatchOrderCommand(r.siloId(),r.productionLineCode(),new MaterialQuantity(r.requestedQuantity().amount(),r.requestedQuantity().unit()),LocalDateTime.parse(r.requestedAt(),DATE_FORMAT));
    }
}
