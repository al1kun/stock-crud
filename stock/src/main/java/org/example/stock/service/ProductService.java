package org.example.stock.service;

import lombok.RequiredArgsConstructor;
import org.example.stock.dto.ProductDtos;
import org.example.stock.dto.ProductFilter;
import org.example.stock.model.Category;
import org.example.stock.model.Product;
import org.example.stock.repository.CategoryRepository;
import org.example.stock.repository.ProductRepository;
import org.example.stock.spec.ProductSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;
    private final CategoryRepository categoryRepo;

    @Transactional(readOnly = true)
    public Page<Product> search(ProductFilter f, Pageable pageable) {
        Specification<Product> spec = Specification
                .where(ProductSpecifications.nameLike(f.q()))
                .and(ProductSpecifications.categoryId(f.categoryId()))
                .and(ProductSpecifications.priceFrom(f.priceFrom()))
                .and(ProductSpecifications.priceTo(f.priceTo()));
        return repo.findAll(spec, pageable);
    }

    @Transactional(readOnly = true)
    public Product get(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    @Transactional
    public Product create(ProductDtos.Create dto) {
        Category cat = categoryRepo.findById(dto.categoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        Product product = Product.builder()
                .name(dto.name())
                .shortDescription(dto.shortDescription())
                .price(dto.price())
                .category(cat)
                .stockQty(dto.stockQty())
                .build();
        return repo.save(product);
    }

    @Transactional
    public Product update(Long id, ProductDtos.Update dto) {
        Product product = get(id);
        Category cat = categoryRepo.findById(dto.categoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        product.setName(dto.name());
        product.setShortDescription(dto.shortDescription());
        product.setPrice(dto.price());
        product.setCategory(cat);
        product.setStockQty(dto.stockQty());
        return repo.save(product);
    }

    @Transactional
    public void delete(Long id) { repo.deleteById(id); }
}
