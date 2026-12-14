package com.nimbleways.springboilerplate.services.implementations;

import java.util.List;

import com.nimbleways.springboilerplate.exceptions.UnsupportedProductTypeException;
import org.springframework.stereotype.Service;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.services.ProductProcessingService;
import com.nimbleways.springboilerplate.services.ProductTypeProcessor;

@Service
public class ProductService implements ProductProcessingService {
    private final List<ProductTypeProcessor> productTypeProcessors;

    public ProductService(List<ProductTypeProcessor> productTypeProcessors) {
        this.productTypeProcessors = productTypeProcessors;
    }

    @Override
    public void processProduct(Product product) {
        ProductTypeProcessor matchingProcessor = productTypeProcessors.stream()
                .filter(candidate -> candidate.supports(product.getType()))
                .findFirst()
                .orElseThrow(() -> new UnsupportedProductTypeException(product.getType()));
        matchingProcessor.process(product);
    }
}