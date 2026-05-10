package com.exercise.observer.retailers;

import com.exercise.observer.models.*;
import lombok.Getter;

import java.util.*;
import java.util.stream.Collectors;

@Getter
public class EZOutdoorHub implements Distributor {
    private final Map<String, Brand> brands;

    private final Set<Product> tents;

    public EZOutdoorHub(List<Brand> brandsList){
        brands = brandsList.stream()
                .collect(Collectors.toMap(Brand::getName, brand -> brand));
        tents = new HashSet<>();
    }

    @Override
    public void update(BrandEvent event) {
        switch (event.type()){
            case PRODUCT_ADDED -> {
                Product temp = event.product();
                if (temp.getType().equals(ProductType.TENT)){
                    if(tents.contains(temp)){
                        System.out.printf("Distributor: %s Already have Item: %s%n", this.getClass().getSimpleName(),
                                event.product().getName());
                        return;
                    }
                    System.out.printf("Distributor: %s Added item: %s%n", this.getClass().getSimpleName(),
                            event.product().getName());
                    tents.add(event.product());
                }
            }
            case PRODUCT_REMOVED -> {
                if(event.product().getType().equals(ProductType.TENT)) {
                    tents.remove(event.product());
                    System.out.printf("Distributor: %s Removed item: %s%n", this.getClass().getSimpleName(),
                            event.product().getName());
                }
                System.out.printf("Distributor: %s Don't have Item: %s%n", this.getClass().getSimpleName(),
                        event.product().getName());
            }
            default -> System.out.println("Invalid Event");
        }
    }

}
