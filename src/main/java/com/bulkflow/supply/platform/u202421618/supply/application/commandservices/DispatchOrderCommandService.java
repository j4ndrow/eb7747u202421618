package com.bulkflow.supply.platform.u202421618.supply.application.commandservices;

import com.bulkflow.supply.platform.u202421618.shared.application.result.*;
import com.bulkflow.supply.platform.u202421618.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202421618.supply.domain.model.aggregates.DispatchOrder;
public interface DispatchOrderCommandService {
    Result<DispatchOrder,ApplicationError> handle(CreateDispatchOrderCommand command);
}
