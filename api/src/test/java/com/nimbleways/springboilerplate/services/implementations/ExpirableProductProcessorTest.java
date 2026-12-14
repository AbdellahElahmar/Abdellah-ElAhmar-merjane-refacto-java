package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ExpirableProductProcessorTest {
    @Mock
    private ProductRepository productRepository;
    @Mock
    private NotificationService notificationService;
    @InjectMocks
    private ExpirableProductProcessor expirableProductProcessor;

    @Test
    void expiredProductShouldBeUnavailableAndNotify() {
        Product product = new Product(null, 10, 3, "EXPIRABLE", "Milk", LocalDate.now().minusDays(1),
                null, null);

        expirableProductProcessor.process(product);

        assertEquals(0, product.getAvailable());
        verify(productRepository).save(product);
        verify(notificationService).sendExpirationNotification("Milk", product.getExpiryDate());
    }

    @Test
    void productExpiringTodayShouldFollowExistingExpiredPath() {
        Product product = new Product(null, 10, 3, "EXPIRABLE", "Milk", LocalDate.now(), null, null);

        expirableProductProcessor.process(product);

        assertEquals(0, product.getAvailable());
        verify(productRepository).save(product);
        verify(notificationService).sendExpirationNotification("Milk", product.getExpiryDate());
    }

    @Test
    void unexpiredProductWithoutStockShouldFollowExistingExpirationFallback() {
        Product product = new Product(null, 10, 0, "EXPIRABLE", "Milk", LocalDate.now().plusDays(1),
                null, null);

        expirableProductProcessor.process(product);

        assertEquals(0, product.getAvailable());
        verify(productRepository).save(product);
        verify(notificationService).sendExpirationNotification("Milk", product.getExpiryDate());
    }
}

