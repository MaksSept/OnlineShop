package org.example.onlineshop.web.controller;


import io.swagger.v3.oas.annotations.Operation;
import org.example.onlineshop.service.ProductService;
import org.example.onlineshop.web.dto.ProductDto;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }
    @GetMapping
    @Operation(summary = "Список товаров с фильтрами и пагинацией")
    public Page<ProductDto> list(@ParameterObject Pageable pageable,
                                 @RequestParam(required = false) Long categoryId,
                                 @RequestParam(required = false) BigDecimal
                                         minPrice,
                                 @RequestParam(required = false) BigDecimal
                                         maxPrice,
                                 @RequestParam(required = false) String q) {
        return service.find(pageable, categoryId, minPrice, maxPrice, q);
    }
}