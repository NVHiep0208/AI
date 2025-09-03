package com.ecommerce.ecommercebackend.dto;

import com.ecommerce.ecommercebackend.common.ValidationUtils;
import java.math.BigDecimal;

public class ProductDto {
    
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private String imageUrl;
    private Integer stockQuantity;
    
    // Constructors
    public ProductDto() {}
    
    public ProductDto(Long id, String name, String description, BigDecimal price, String category, String imageUrl, Integer stockQuantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
        this.stockQuantity = stockQuantity;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = ValidationUtils.sanitizeInput(name);
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = ValidationUtils.sanitizeInput(description);
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = ValidationUtils.sanitizeInput(category);
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = ValidationUtils.sanitizeInput(imageUrl);
    }
    
    public Integer getStockQuantity() {
        return stockQuantity;
    }
    
    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    // Validation method
    public boolean isValid() {
        return ValidationUtils.isValidProductName(name) &&
               ValidationUtils.isValidPrice(price != null ? price.doubleValue() : null) &&
               ValidationUtils.isValidCategory(category);
    }
}
