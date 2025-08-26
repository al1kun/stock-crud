package org.example.stock.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.stock.dto.OrderDtos;
import org.example.stock.dto.OrderResponse;
import org.example.stock.model.Order;
import org.example.stock.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.example.stock.controller.mapper.OrderMapper.toResponse;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PreAuthorize("hasAnyRole('CLIENT','ADMIN')")
    @PostMapping()
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody OrderDtos.Create req) {
        Order order = service.create(req);
        return ResponseEntity.ok(toResponse(order));
    }

    @PreAuthorize("hasAnyRole('CLIENT','ADMIN')")
    @GetMapping("/{id}")
    public OrderResponse get(@PathVariable Long id) {
        Order order = service.get(id);
        return toResponse(order);
    }
}
