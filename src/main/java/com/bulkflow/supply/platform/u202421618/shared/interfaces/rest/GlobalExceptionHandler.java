package com.bulkflow.supply.platform.u202421618.shared.interfaces.rest;

import com.bulkflow.supply.platform.u202421618.supply.domain.model.exceptions.application.exceptions.SupplyException;
import jakarta.persistence.OptimisticLockException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.format.DateTimeParseException;
import java.util.Locale;

@RestControllerAdvice @RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final MessageSource messages;
    public record ErrorResource(String message) {}
    private ResponseEntity<ErrorResource> error(int status,String key,Locale locale) {
        return ResponseEntity.status(status).body(new ErrorResource(messages.getMessage(key,null,key,locale)));
    }
    @ExceptionHandler(SupplyException.class)
    public ResponseEntity<ErrorResource> handleSupply(SupplyException ex,Locale locale) { return error(ex.getError().status(),ex.getError().messageKey(),locale); }
    @ExceptionHandler({MethodArgumentNotValidException.class,HttpMessageNotReadableException.class,IllegalArgumentException.class,DateTimeParseException.class})
    public ResponseEntity<ErrorResource> handleInvalid(Exception ex,Locale locale) { return error(400,"request.invalid",locale); }
    @ExceptionHandler({OptimisticLockingFailureException.class,OptimisticLockException.class})
    public ResponseEntity<ErrorResource> handleConflict(Exception ex,Locale locale) { return error(409,"silo.conflict",locale); }
}
v