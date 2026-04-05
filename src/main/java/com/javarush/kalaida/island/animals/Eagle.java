package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Eagle extends Animal implements Predator {

    public Eagle () {
        super(AnimalsAndPlantParam.WEIGHT_OF_EAGLE, AnimalsAndPlantParam.EAGLES_RANGE,
                AnimalsAndPlantParam.EAGLES_SATIETY, AnimalsAndPlantParam.EAGLeS_HUNGRY_PER_TIC,
                AnimalsAndPlantParam.EAGLES_CHANCE_OF_REPRODUCTION, AnimalsAndPlantParam.EAGLES_SUCCESS_OF_HUNT,
                AnimalsAndPlantParam.EAGLES_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Predator.super.eat(location, animal, successOfTheHunt);
    }
}
