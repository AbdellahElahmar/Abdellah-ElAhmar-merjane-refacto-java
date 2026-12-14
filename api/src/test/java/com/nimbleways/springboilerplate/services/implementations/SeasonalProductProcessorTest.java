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
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class SeasonalProductProcessorTest {
    @Mock
    private ProductRepository productRepository;
    @Mock
    private NotificationService notificationService;
    @InjectMocks
    private SeasonalProductProcessor seasonalProductProcessor;

    @Test
    void seasonalProductInSeasonWithStockShouldDecrement() {
        Product product = new Product(null, 10, 2, "SEASONAL", "Fruit", null,
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(1));

        seasonalProductProcessor.process(product);

        assertEquals(1, product.getAvailable());
        verify(productRepository).save(product);
        verifyNoInteractions(notificationService);
    }

    @Test
    void seasonalProductOutOfStockAndRestockBeforeSeasonEndShouldNotifyDelay() {
        Product product = new Product(null, 5, 0, "SEASONAL", "Fruit", null,
                LocalDate.now().minusDays(1), LocalDate.now().plusDays(30));

        seasonalProductProcessor.process(product);

        verify(productRepository).save(product);
        verify(notificationService).sendDelayNotification(5, "Fruit");
    }

    @Test
    void seasonalProductUnavailableForRemainingSeasonShouldNotifyAndClearStock() {
        Product product = new Product(null, 10, 0, "SEASONAL", "Fruit", null,
                LocalDate.now().minusDays(2), LocalDate.now().plusDays(1));

        seasonalProductProcessor.process(product);

        assertEquals(0, product.getAvailable());
        verify(productRepository).save(product);
        verify(notificationService).sendOutOfStockNotification("Fruit");
    }
}

