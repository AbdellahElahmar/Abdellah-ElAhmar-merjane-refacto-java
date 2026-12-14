package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.exceptions.UnsupportedProductTypeException;
import com.nimbleways.springboilerplate.services.ProductTypeProcessor;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProductServiceTest {
    @Test
    void delegatesToProcessorThatSupportsProductType() {
        ProductTypeProcessor normalProcessor = Mockito.mock(ProductTypeProcessor.class);
        ProductTypeProcessor seasonalProcessor = Mockito.mock(ProductTypeProcessor.class);
        ProductService productService = new ProductService(List.of(normalProcessor, seasonalProcessor));
        Product product = new Product(null, 10, 1, "SEASONAL", "Fruit", null, null, null);
        when(normalProcessor.supports("SEASONAL")).thenReturn(false);
        when(seasonalProcessor.supports("SEASONAL")).thenReturn(true);

        productService.processProduct(product);

        verify(normalProcessor).supports("SEASONAL");
        verify(seasonalProcessor).process(product);
        verify(normalProcessor, never()).process(product);
    }

    @Test
    void throwsWhenProductTypeHasNoProcessor() {
        ProductTypeProcessor processor = Mockito.mock(ProductTypeProcessor.class);
        ProductService productService = new ProductService(List.of(processor));
        Product product = new Product(null, 10, 1, "UNKNOWN", "Other", null, null, null);
        when(processor.supports("UNKNOWN")).thenReturn(false);

        UnsupportedProductTypeException exception = assertThrows(UnsupportedProductTypeException.class,
                () -> productService.processProduct(product));

        assertEquals("Unsupported product type: UNKNOWN", exception.getMessage());
        verify(processor).supports("UNKNOWN");
        verify(processor, never()).process(product);
    }
}

