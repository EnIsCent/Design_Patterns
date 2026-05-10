package com.exercise.observer.models;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Getter
public abstract class Brand {
    protected String name;
    protected final List<Distributor> distributors = new CopyOnWriteArrayList<>();
    protected final List<Product> products = new ArrayList<>();

    protected void updateDistributors(BrandEvent event){
        for(Distributor d : distributors){
            d.update(event);
        }
    }

    public boolean addDistributor(Distributor distributor){
        return distributors.add(distributor);
    }

    public boolean removeDistributor(Distributor distributor){
        return distributors.remove(distributor);
    }

    public void addItem(Product product){
        products.add(product);
        this.updateDistributors(new BrandEvent(BrandEvent.EventType.PRODUCT_ADDED, this, product));
    }
    public void removeItem(Product product){
        products.remove(product);
        this.updateDistributors(new BrandEvent(BrandEvent.EventType.PRODUCT_REMOVED, this, product));
    }
}
