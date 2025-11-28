package org.example.onlineshop.mapper;

import org.example.onlineshop.domain.Product;
import org.example.onlineshop.web.dto.ProductDto;
import org.mapstruct.Mapper;
import org.springframework.web.bind.annotation.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    ProductDto toDto(Product entity);
}