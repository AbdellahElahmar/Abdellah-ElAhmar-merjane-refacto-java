package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.exceptions.OrderNotFoundException;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.services.OrderProcessingService;
import com.nimbleways.springboilerplate.services.ProductProcessingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService implements OrderProcessingService {
    private final OrderRepository orderRepository;
    private final ProductProcessingService productProcessingService;

    public OrderService(OrderRepository orderRepository, ProductProcessingService productProcessingService) {
        this.orderRepository = orderRepository;
        this.productProcessingService = productProcessingService;
    }

    @Transactional
    @Override
    public Long processOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        for (Product product : order.getItems()) {
            productProcessingService.processProduct(product);
        }

        return order.getId();
    }
}

