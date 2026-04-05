package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Horse extends Animal implements Herbivore {

    public Horse () {
        super(AnimalsAndPlantParam.WEIGHT_OF_HORSE, AnimalsAndPlantParam.HORSES_RANGE,
                AnimalsAndPlantParam.HORSES_SATIETY, AnimalsAndPlantParam.HORSES_HUNGRY_PER_TIC,
                AnimalsAndPlantParam.HORSES_CHANCE_OF_REPRODUCTION, AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT,
                AnimalsAndPlantParam.HORSES_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
