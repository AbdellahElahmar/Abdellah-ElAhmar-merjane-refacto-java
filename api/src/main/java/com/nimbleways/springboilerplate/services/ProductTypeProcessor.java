package com.nimbleways.springboilerplate.services;

import com.nimbleways.springboilerplate.entities.Product;

public interface ProductTypeProcessor {
    boolean supports(String productType);

    void process(Product product);
}

