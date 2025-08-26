package org.example.stock.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class OrderDtos {

    @Schema(name = "OrderItem")
    public record Item(@NotNull Long productId, @Positive Integer qty) {}

    @Schema(name = "OrderCreateRequest")
    public record Create(@NotEmpty List<Item> items) {}
}