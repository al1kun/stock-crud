package org.example.stock.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "OrderItemResponse")
public record OrderItemResponse(
        Long productId,
        String productName,
        Integer qty,
        BigDecimal unitPrice,
        BigDecimal lineTotal
) {}
