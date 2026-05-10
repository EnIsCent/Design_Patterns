package com.exercise.observer;

import com.exercise.observer.brands.mh.MountainHiker;
import com.exercise.observer.brands.mh.products.Table;
import com.exercise.observer.brands.nh.NatureHike;
import com.exercise.observer.brands.nh.products.Tent;
import com.exercise.observer.models.Brand;
import com.exercise.observer.retailers.Altitude;
import com.exercise.observer.retailers.EZOutdoorHub;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ObserverMain {

    public static void main(String[] args) {
        List<Brand> brands = new ArrayList<>();

        MountainHiker mh = new MountainHiker();
        brands.add(mh);

        NatureHike nh = new NatureHike();
        brands.add(nh);

        EZOutdoorHub ez = new EZOutdoorHub(brands);
        Altitude altitude = new Altitude(brands);

        for(Brand brand : brands){
            brand.addDistributor(ez);
            brand.addDistributor(altitude);
        }


        Tent item1 = new Tent(nh, 1);
        nh.addItem(item1);
        mh.addItem(item1);

        Table item2 = new Table(mh, 2);
        mh.addItem(item2);
        nh.addItem(item2);


        CompletableFuture<Void> f1 = item1.setup();
        CompletableFuture<Void> f2 = item2.setup();
        CompletableFuture<Void> f3 = item1.setup();
        CompletableFuture<Void> f4 = item2.setup();

        CompletableFuture.allOf(f1, f2, f3, f4).join();


    }

}
