package org.example.stock.spec;

import org.example.stock.model.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecifications {
    public static Specification<Product> nameLike(String q) {
        if (q == null || q.isBlank()) return null;
        String like = "%" + q.trim().toLowerCase() + "%";
        return (root, cq, cb) -> cb.like(cb.lower(root.get("name")), like);
    }

    public static Specification<Product> categoryId(Long categoryId) {
        if (categoryId == null) return null;
        return (root, cq, cb) -> cb.equal(root.get("category").get("id"), categoryId);
    }

    public static Specification<Product> priceFrom(BigDecimal from) {
        if (from == null) return null;
        return (root, cq, cb) -> cb.greaterThanOrEqualTo(root.get("price"), from);
    }

    public static Specification<Product> priceTo(BigDecimal to) {
        if (to == null) return null;
        return (root, cq, cb) -> cb.lessThanOrEqualTo(root.get("price"), to);
    }
}
