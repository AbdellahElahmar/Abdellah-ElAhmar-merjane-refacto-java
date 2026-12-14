package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.utils.Annotations.UnitTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
@UnitTest
class NormalProductProcessorTest {
    @Mock
    private NotificationService notificationService;
    @Mock
    private ProductRepository productRepository;
    @InjectMocks
    private NormalProductProcessor normalProductProcessor;

    @Test
    void normalProductWithoutStockAndWithLeadTimeShouldNotifyDelay() {
        Product product = new Product(null, 15, 0, "NORMAL", "RJ45 Cable", null, null, null);

        normalProductProcessor.process(product);

        assertEquals(0, product.getAvailable());
        Mockito.verify(productRepository).save(product);
        Mockito.verify(notificationService).sendDelayNotification(15, "RJ45 Cable");
    }

    @Test
    void normalProductWithStockShouldDecrementAndSave() {
        Product product = new Product(null, 15, 2, "NORMAL", "Cable", null, null, null);

        normalProductProcessor.process(product);

        assertEquals(1, product.getAvailable());
        Mockito.verify(productRepository).save(product);
        Mockito.verifyNoInteractions(notificationService);
    }

    @Test
    void normalProductWithoutStockAndWithoutLeadTimeShouldDoNothing() {
        Product product = new Product(null, 0, 0, "NORMAL", "Cable", null, null, null);

        normalProductProcessor.process(product);

        assertEquals(0, product.getAvailable());
        Mockito.verifyNoInteractions(productRepository, notificationService);
    }
}

