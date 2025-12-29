package com.example.inventoryservice.query.service;


import lombok.AllArgsConstructor;
import com.example.inventoryservice.query.entities.Category;
import com.example.inventoryservice.query.entities.Product;
import com.example.inventoryservice.query.queries.*;
import com.example.inventoryservice.query.repo.CategoryRepository;
import com.example.inventoryservice.query.repo.ProductRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class InventoryQueryHandler {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    // ========== PRODUCT QUERIES ==========

    @QueryHandler
    public List<Product> on(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @QueryHandler
    public Product on(GetProductByIdQuery query) {
        return productRepository.findById(query.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @QueryHandler
    public List<Product> on(GetProductsByCategoryQuery query) {
        return productRepository.findByCategoryId(query.getCategoryId());
    }

    // ========== CATEGORY QUERIES ==========

    @QueryHandler
    public List<Category> on(GetAllCategoriesQuery query) {
        return categoryRepository.findAll();
    }

    @QueryHandler
    public Category on(GetCategoryByIdQuery query) {
        return categoryRepository.findById(query.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }
}