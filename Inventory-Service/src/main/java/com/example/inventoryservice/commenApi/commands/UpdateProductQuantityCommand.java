package com.example.inventoryservice.commenApi.commands;

import lombok.Getter;

public class UpdateProductQuantityCommand extends BaseCommand<String> {
    @Getter
    private int quantity;

    public UpdateProductQuantityCommand(String id, int quantity) {
        super(id);
        this.quantity = quantity;
    }
}