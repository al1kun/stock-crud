package org.example.stock.service;

import lombok.RequiredArgsConstructor;
import org.example.stock.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockService {
    private final ProductRepository productRepo;

    @Transactional
    public void reserve(Long productId, int qty) {
        int updated = productRepo.decrementStockIfAvailable(productId, qty);
        if (updated != 1) throw new IllegalStateException("Insufficient stock for product " + productId);
    }

    @Transactional
    public void release(Long productId, int qty) {
        productRepo.incrementStock(productId, qty);
    }
}
