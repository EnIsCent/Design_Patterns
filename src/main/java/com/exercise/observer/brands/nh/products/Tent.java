package com.exercise.observer.brands.nh.products;

import com.exercise.observer.models.Brand;
import com.exercise.observer.models.Product;
import com.exercise.observer.models.ProductType;
import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.CompletableFuture;

@Getter
@Setter
public class Tent extends Product {

    public Tent(Brand brand, int id){
        super();
        super.id = id;
        super.name = "Village 13";
        super.type = ProductType.TENT;
    }

    @Override
    public CompletableFuture<Void> setup() {
        System.out.printf("Setting up the tent: %s%n", super.name);
        return CompletableFuture.runAsync(
                () -> {
                    try {
                        Thread.sleep(10000L);
                        System.out.printf("Setup for %s has been completed%n", super.name);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
    }
}
