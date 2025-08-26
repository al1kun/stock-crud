package org.example.stock.dto;

import java.math.BigDecimal;

public record ProductFilter(String q, Long categoryId, BigDecimal priceFrom, BigDecimal priceTo) {}
