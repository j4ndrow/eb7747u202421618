package com.bulkflow.supply.platform.u202421618.shared.application.result;

/** Represents the outcome of an operation.
 * @author Jose Alejandro Tello Lima
 */
public sealed interface Result<T,E> {
    record Success<T,E>(T value) implements Result<T,E> {}
    record Failure<T,E>(E error) implements Result<T,E> {}
    static <T,E> Result<T,E> success(T value) { return new Success<>(value); }
    static <T,E> Result<T,E> failure(E error) { return new Failure<>(error); }
}
