package com.exercise.observer.brands.mh;

import com.exercise.observer.models.Brand;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MountainHiker extends Brand {

    public MountainHiker(){
        super();
        super.name = "Mountain Hiker";
    }
}
