package com.example.inventoryservice.commenApi.commands;


import com.example.inventoryservice.commenApi.enums.ProductStatus;
import lombok.Getter;

public class UpdateProductStatusCommand extends BaseCommand<String> {
    @Getter private ProductStatus status;

    public UpdateProductStatusCommand(String id, ProductStatus status) {
        super(id);
        this.status = status;
    }
}