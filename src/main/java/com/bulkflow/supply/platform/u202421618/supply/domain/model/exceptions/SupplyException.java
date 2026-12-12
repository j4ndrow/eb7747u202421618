package com.bulkflow.supply.platform.u202421618.supply.domain.model.exceptions;

import com.bulkflow.supply.platform.u202421618.shared.application.result.ApplicationError;
import lombok.Getter;
@Getter
public class SupplyException extends RuntimeException {
    private final ApplicationError error;
    public SupplyException(int status,String key) { super(key); this.error=new ApplicationError(status,key); }
}
