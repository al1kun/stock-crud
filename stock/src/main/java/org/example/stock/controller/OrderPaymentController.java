package org.example.stock.controller;

import lombok.RequiredArgsConstructor;
import org.example.stock.controller.mapper.OrderMapper;
import org.example.stock.dto.OrderResponse;
import org.example.stock.model.Order;
import org.example.stock.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.example.stock.controller.mapper.OrderMapper.toResponse;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderPaymentController {

    private final PaymentService paymentService;

    @PreAuthorize("hasAnyRole('CLIENT','ADMIN')")
    @PostMapping("/{id}/pay")
    public ResponseEntity<OrderResponse> pay(@PathVariable Long id) {
        Order order  = paymentService.pay(id);
        return ResponseEntity.ok(OrderMapper.toResponse(order));
    }

    @PreAuthorize("hasAnyRole('CLIENT','ADMIN')")
    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(paymentService.cancel(id)));
    }
}
