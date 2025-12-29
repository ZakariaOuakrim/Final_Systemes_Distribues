package com.example.inventoryservice.query.entities;

import com.example.inventoryservice.query.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.Instant;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Product {
    @Id
    private String id;
    private String name;
    private double price;
    private int quantity;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    private Instant createdAt;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}