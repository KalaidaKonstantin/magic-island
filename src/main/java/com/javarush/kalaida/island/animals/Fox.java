package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Fox extends Animal implements Predator {

    public Fox () {
        super(AnimalsAndPlantParam.WEIGHT_OF_FOX, AnimalsAndPlantParam.FOXS_RANGE, AnimalsAndPlantParam.FOXS_SATIETY,
                AnimalsAndPlantParam.FOXS_HUNGRY_PER_TIC, AnimalsAndPlantParam.FOXS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.FOXS_SUCCESS_OF_HUNT, AnimalsAndPlantParam.FOXS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Predator.super.eat(location, animal, successOfTheHunt);
    }
}
