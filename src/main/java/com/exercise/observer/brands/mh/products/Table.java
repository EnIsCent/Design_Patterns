package com.exercise.observer.brands.mh.products;

import com.exercise.observer.models.Brand;
import com.exercise.observer.models.Product;
import com.exercise.observer.models.ProductType;

import java.util.concurrent.CompletableFuture;

public class Table extends Product {

    public Table(Brand brand, int id){
        super();
        super.id = id;
        super.brand = brand;
        super.name = "IGT Table";
        super.type = ProductType.TABLE;
    }

    @Override
    public CompletableFuture<Void> setup() {
        System.out.printf("Setting up the Table: %s%n", super.name);
        return CompletableFuture.runAsync(
                () -> {
                    try {
                        Thread.sleep(5000L);
                        System.out.printf("Setup for %s has been completed%n", super.name);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
    }
}
