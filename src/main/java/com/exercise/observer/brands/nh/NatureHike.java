package com.exercise.observer.brands.nh;

import com.exercise.observer.models.Brand;
import com.exercise.observer.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NatureHike extends Brand {

    public NatureHike(){
        super();
        super.name = "Nature Hike";
    }
}
