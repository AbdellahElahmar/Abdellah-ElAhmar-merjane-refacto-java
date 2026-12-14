package com.nimbleways.springboilerplate.exceptions;

public final class UnsupportedProductTypeException extends RuntimeException {
    public UnsupportedProductTypeException(String productType) {
        super("Unsupported product type: " + productType);
    }
}

