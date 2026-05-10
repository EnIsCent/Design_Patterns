package com.exercise.observer.models;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.CompletableFuture;

@Getter
@EqualsAndHashCode
public abstract class Product {
    protected int id;
    protected String name;
    protected ProductType type;
    @Setter
    protected Brand brand;

    public abstract CompletableFuture<Void> setup();
}
