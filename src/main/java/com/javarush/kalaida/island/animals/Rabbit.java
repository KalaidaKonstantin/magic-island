package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Rabbit extends Animal implements Herbivore {

    public Rabbit () {
        super(AnimalsAndPlantParam.WEIGHT_OF_RABBIT, AnimalsAndPlantParam.RABBITS_RANGE,
                AnimalsAndPlantParam.RABBITS_SATIETY, AnimalsAndPlantParam.RABBITS_HUNGRY_PER_TIC,
                AnimalsAndPlantParam.RABBITS_CHANCE_OF_REPRODUCTION, AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT,
                AnimalsAndPlantParam.RABBITS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
