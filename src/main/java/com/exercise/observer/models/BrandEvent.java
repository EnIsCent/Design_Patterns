package com.exercise.observer.models;

public record BrandEvent(EventType type, Brand source, Product product) {
    public enum EventType{
        PRODUCT_ADDED, PRODUCT_REMOVED
    }
}
