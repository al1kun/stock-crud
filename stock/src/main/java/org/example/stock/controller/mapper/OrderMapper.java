package org.example.stock.controller.mapper;

import org.example.stock.dto.OrderItemResponse;
import org.example.stock.dto.OrderResponse;
import org.example.stock.model.Order;

import java.util.List;

public final class OrderMapper {
    private OrderMapper() {}

    public static OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(i -> new OrderItemResponse(
                        i.getProduct().getId(),
                        i.getProduct().getName(),
                        i.getQty(),
                        i.getUnitPrice(),
                        i.getLineTotal()))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getStatus().name(),
                order.getTotal(),
                items
        );
    }
}
