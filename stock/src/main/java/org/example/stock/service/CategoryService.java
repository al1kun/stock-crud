package org.example.stock.service;

import lombok.RequiredArgsConstructor;
import org.example.stock.dto.CategoryDto;
import org.example.stock.model.Category;
import org.example.stock.repository.CategoryRepository;
import org.example.stock.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository repo;
    private final ProductRepository productRepo;

    @Transactional(readOnly = true)
    public List<Category> findAll() { return repo.findAll(); }

    @Transactional(readOnly = true)
    public Category get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found")); }

    @Transactional
    public Category create(CategoryDto dto) {
        if (repo.existsByNameIgnoreCase(dto.name())) throw new IllegalArgumentException("Category name must be unique");
        Category category = Category.builder().name(dto.name()).description(dto.description()).build();
        return repo.save(category);
    }

    @Transactional
    public Category update(Long id, CategoryDto dto) {
        Category category = get(id);
        category.setName(dto.name()); category.setDescription(dto.description());
        return repo.save(category);
    }

    @Transactional
    public void delete(Long id) {
        if (productRepo.existsByCategory_Id(id)) throw new IllegalStateException("Category in use by products");
        repo.deleteById(id);
    }
}
