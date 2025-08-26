package org.example.stock.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.stock.dto.ProductDtos;
import org.example.stock.dto.ProductFilter;
import org.example.stock.model.Product;
import org.example.stock.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

import static org.springframework.data.domain.Sort.Direction.fromString;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @GetMapping
    public Page<ProductDtos.Response> find(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String priceFrom,
            @RequestParam(required = false) String priceTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name,asc") String sort
    ) {
        String[] parts = sort.split(",");
        PageRequest pageable = PageRequest.of(page, size, Sort.by(fromString(parts.length>1?parts[1]:"asc"), parts[0]));
        ProductFilter filter = new ProductFilter(
                q,
                categoryId,
                priceFrom == null ? null : new BigDecimal(priceFrom),
                priceTo == null ? null : new BigDecimal(priceTo));
        return service.search(filter, pageable).map(product ->
                new ProductDtos.Response(
                        product.getId(), product.getName(), product.getShortDescription(),
                        product.getPrice(), product.getCategory().getId(), product.getStockQty()
                )
        );
    }

    @GetMapping("/{id}")
    public ProductDtos.Response get(@PathVariable Long id) {
        Product product = service.get(id);
        return new ProductDtos.Response(
                product.getId(), product.getName(), product.getShortDescription(),
                product.getPrice(), product.getCategory().getId(), product.getStockQty());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProductDtos.Response> create(@Valid @RequestBody ProductDtos.Create dto) {
        Product product = service.create(dto);
        return ResponseEntity.ok(new ProductDtos.Response(
                product.getId(), product.getName(), product.getShortDescription(),
                product.getPrice(), product.getCategory().getId(), product.getStockQty()));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ProductDtos.Response update(@PathVariable Long id, @Valid @RequestBody ProductDtos.Update dto) {
        Product product = service.update(id, dto);
        return new ProductDtos.Response(
                product.getId(), product.getName(), product.getShortDescription(),
                product.getPrice(), product.getCategory().getId(), product.getStockQty());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
