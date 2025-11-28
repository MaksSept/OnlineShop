package org.example.onlineshop.repository;

import org.example.onlineshop.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface    ProductRepository extends JpaRepository <Product, Long> {

    @Query("select p from Product p \n" +
            "where (:categoryId is null or p.category.id = :categoryId)\n" +
            " and (:minPrice is null or p.price >= :minPrice)\n" +
            " and (:maxPrice is null or p.price <= :maxPrice)\n" +
            " and (:q is null or lower(p.name) like lower(concat('%', :q, '%'))\n" +
            " or lower(p.description) like lower(concat('%', :q,'%')))\n" +
            " and p.active = true")
    Page<Product> search(@Param("categoryId") Long categoryId,
                         @Param("minPrice") BigDecimal minPrice,
                         @Param("maxPrice") BigDecimal maxPrice,
                         @Param("q") String q,
                         Pageable pageable);
}

