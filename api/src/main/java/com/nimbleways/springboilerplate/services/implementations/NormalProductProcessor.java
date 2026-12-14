package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.ProductTypeProcessor;
import org.springframework.stereotype.Component;

@Component
public class NormalProductProcessor implements ProductTypeProcessor {
    private final ProductRepository productRepository;
    private final NotificationService notificationService;

    public NormalProductProcessor(ProductRepository productRepository, NotificationService notificationService) {
        this.productRepository = productRepository;
        this.notificationService = notificationService;
    }

    @Override
    public boolean supports(String productType) {
        return "NORMAL".equals(productType);
    }

    @Override
    public void process(Product product) {
        if (product.getAvailable() > 0) {
            product.setAvailable(product.getAvailable() - 1);
            productRepository.save(product);
        } else {
            int leadTime = product.getLeadTime();
            if (leadTime > 0) {
                product.setLeadTime(leadTime);
                productRepository.save(product);
                notificationService.sendDelayNotification(leadTime, product.getName());
            }
        }
    }
}

