package org.example.stock.service;

import lombok.RequiredArgsConstructor;
import org.example.stock.dto.OrderDtos;
import org.example.stock.model.Order;
import org.example.stock.model.OrderItem;
import org.example.stock.model.OrderStatus;
import org.example.stock.model.Product;
import org.example.stock.repository.OrderRepository;
import org.example.stock.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final StockService stockService;

    @Transactional
    public Order create(OrderDtos.Create req) {
        Order order = new Order();
        order.setStatus(OrderStatus.NEW);

        BigDecimal total = BigDecimal.ZERO;

        for (OrderDtos.Item i : req.items()) {
            Product product = productRepo.findById(i.productId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found: " + i.productId()));

            stockService.reserve(product.getId(), i.qty());

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .qty(i.qty())
                    .unitPrice(product.getPrice())
                    .lineTotal(product.getPrice().multiply(BigDecimal.valueOf(i.qty())))
                    .build();

            order.getItems().add(item);
            total = total.add(item.getLineTotal());
        }
        order.setTotal(total);
        return orderRepo.save(order);
    }

    @Transactional(readOnly = true)
    public Order get(Long id) {
        return orderRepo.findWithItemsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
    }
}
