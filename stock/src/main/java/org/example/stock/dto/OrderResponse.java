package org.example.stock.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(name = "OrderResponse")
public record OrderResponse(
        Long id,
        String status,
        BigDecimal total,
        List<OrderItemResponse> items
) {}
