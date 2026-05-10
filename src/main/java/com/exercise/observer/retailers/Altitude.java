package com.exercise.observer.retailers;

import com.exercise.observer.models.*;
import lombok.Getter;

import java.util.*;
import java.util.stream.Collectors;

@Getter
public class Altitude implements Distributor {
    private final Map<String, Brand> brands;

    private final Set<Product> tables;

    public Altitude(List<Brand> brandsList){
        brands = brandsList.stream()
                .collect(Collectors.toMap(Brand::getName, brand -> brand));
        tables = new HashSet<>();

    }

    @Override
    public void update(BrandEvent event) {
        switch (event.type()){
            case PRODUCT_ADDED -> {
                Product temp = event.product();
                if (temp.getType().equals(ProductType.TABLE)){
                    if(tables.contains(temp)){
                        System.out.printf("Distributor: %s Already have Item: %s%n", this.getClass().getSimpleName(),
                                event.product().getName());
                        return;
                    }
                    tables.add(temp);
                    System.out.printf("Distributor: %s Added item: %s%n", this.getClass().getSimpleName(),
                            event.product().getName());


                }
            }
            case PRODUCT_REMOVED -> {
                if(event.product().getType().equals(ProductType.TABLE)) {
                    tables.remove(event.product());
                    System.out.printf("Distributor: %s Removed item: %s%n", this.getClass().getSimpleName(),
                            event.product().getName());
                }
                System.out.printf("Distributor: %s Don't have Item: %s", this.getClass().getSimpleName(),
                        event.product().getName());
            }

            default -> System.out.println("Invalid Event");
        }
    }
}
