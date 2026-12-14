package com.nimbleways.springboilerplate.exceptions;

public final class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("Order " + orderId + " not found");
    }
}


