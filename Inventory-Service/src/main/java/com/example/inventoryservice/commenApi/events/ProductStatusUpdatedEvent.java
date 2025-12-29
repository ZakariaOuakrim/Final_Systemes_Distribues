package com.example.inventoryservice.commenApi.events;


import com.example.inventoryservice.commenApi.enums.ProductStatus;
import lombok.Getter;

public class ProductStatusUpdatedEvent extends BaseEvent<String> {
    @Getter
    private ProductStatus status;

    public ProductStatusUpdatedEvent(String id, ProductStatus status) {
        super(id);
        this.status = status;
    }
}