package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.services.ProductProcessingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private ProductProcessingService productProcessingService;
    @InjectMocks
    private OrderService orderService;

    @Test
    void processOrderDelegatesEachProductAndReturnsOrderId() {
        Long orderId = 42L;
        Product product = new Product();
        Order order = new Order(orderId, Collections.singleton(product));
        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));

        Long result = orderService.processOrder(orderId);

        assertEquals(orderId, result);
        verify(productProcessingService).processProduct(product);
    }

    @Test
    void processOrderReturnsNotFoundWhenOrderDoesNotExist() {
        Long orderId = 42L;
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        OrderNotFoundException exception = assertThrows(OrderNotFoundException.class,
                () -> orderService.processOrder(orderId));

        assertEquals("Order 42 not found", exception.getMessage());
        verify(productProcessingService, never()).processProduct(org.mockito.ArgumentMatchers.any());
    }
}


