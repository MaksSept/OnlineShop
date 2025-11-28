package org.example.onlineshop.service;


import org.example.onlineshop.mapper.ProductMapper;
import org.example.onlineshop.repository.ProductRepository;
import org.example.onlineshop.web.dto.ProductDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
@Service
public class ProductService {
    private final ProductRepository repo;
    private final ProductMapper mapper;
    public ProductService(ProductRepository repo, ProductMapper mapper) {
        this.repo = repo; this.mapper = mapper;
    }
    public Page<ProductDto> find(Pageable pageable,
                                 Long categoryId,
                                 BigDecimal minPrice,
                                 BigDecimal maxPrice,
                                 String q) {
        return repo.search(categoryId, minPrice, maxPrice, q, pageable)
                .map(mapper::toDto);
    }
}
