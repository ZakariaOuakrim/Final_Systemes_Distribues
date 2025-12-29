package com.example.inventoryservice.query.entities;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.Instant;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Category {
    @Id
    private String id;
    private String name;
    private String description;
    private Instant createdAt;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}