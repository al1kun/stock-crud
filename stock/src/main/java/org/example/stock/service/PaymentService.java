package org.example.stock.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.stock.model.Order;
import org.example.stock.model.OrderStatus;
import org.example.stock.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {
    private final OrderRepository orderRepo;
    private final StockService stockService;

    @Transactional
    public Order pay(Long id) {
        Order order = orderRepo.findWithItemsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        log.info("Pay attempt for order {} with status {}", id, order.getStatus());

        switch (order.getStatus()) {
            case NEW -> {
                order.setStatus(OrderStatus.PAID);
                return orderRepo.save(order);
            }
            case PAID -> {
                log.info("Order {} already PAID, returning idempotent success", id);
                return order;
            }
            case CANCELED -> throw new IllegalStateException("Canceled order cannot be paid");
            default -> throw new IllegalStateException("Unsupported order status: " + order.getStatus());
        }
    }

    @Transactional
    public Order cancel(Long id) {
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
        log.info("Cancel attempt for order {} with status {}", id, order.getStatus());

        if (order.getStatus() != OrderStatus.NEW){
            throw new IllegalStateException("Only NEW orders can be canceled");
        }
        order.getItems().forEach(item -> stockService.release(item.getProduct().getId(), item.getQty()));
        order.setStatus(OrderStatus.CANCELED);
        return orderRepo.save(order);
    }
}
