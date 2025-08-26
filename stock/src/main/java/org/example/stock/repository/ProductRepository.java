package org.example.stock.repository;

import org.example.stock.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("update Product p set p.stockQty = p.stockQty - :qty " +
            "where p.id = :productId and p.stockQty >= :qty")
    int decrementStockIfAvailable(@Param("productId") Long productId, @Param("qty") int qty);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("update Product p set p.stockQty = p.stockQty + :qty where p.id = :productId")
    int incrementStock(@Param("productId") Long productId, @Param("qty") int qty);

    boolean existsByCategory_Id(Long categoryId);
}