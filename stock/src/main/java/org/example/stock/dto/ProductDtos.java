package org.example.stock.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class ProductDtos {

    @Schema(name = "ProductCreateRequest")
    public record Create(
            @NotBlank
            String name,

            @NotBlank
            String shortDescription,

            @NotNull
            @PositiveOrZero
            BigDecimal
            price,

            @NotNull
            Long categoryId,

            @NotNull
            @PositiveOrZero
            Integer stockQty
    ) {}

    @Schema(name = "ProductUpdateRequest")
    public record Update(
            @NotBlank
            String name,

            @NotBlank
            String shortDescription,

            @NotNull
            @PositiveOrZero
            BigDecimal
            price,

            @NotNull
            Long categoryId,

            @NotNull
            @PositiveOrZero
            Integer stockQty
    ) {}

    @Schema(name = "ProductResponse")
    public record Response(
            Long id,
            String name,
            String shortDescription,
            BigDecimal price,
            Long categoryId,
            Integer stockQty
    ) {}
}
