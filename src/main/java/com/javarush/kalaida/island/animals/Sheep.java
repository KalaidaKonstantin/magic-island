package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Sheep extends Animal implements Herbivore {

    public Sheep () {
        super(AnimalsAndPlantParam.WEIGHT_OF_SHEEP, AnimalsAndPlantParam.SHEEPS_RANGE,
                AnimalsAndPlantParam.SHEEPS_SATIETY, AnimalsAndPlantParam.SHEEPS_HUNGRY_PER_TIC,
                AnimalsAndPlantParam.SHEEPS_CHANCE_OF_REPRODUCTION, AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT,
                AnimalsAndPlantParam.SHEEPS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
