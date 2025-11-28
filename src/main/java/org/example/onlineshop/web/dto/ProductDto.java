package org.example.onlineshop.web.dto;

import java.math.BigDecimal;

public class ProductDto {
    public Long id;
    public String name;
    public String sku;
    public String description;
    public BigDecimal price;
    public boolean active;
    public Long categoryId;
    public String categoryName;
}