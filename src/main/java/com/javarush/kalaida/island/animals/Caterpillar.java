package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Caterpillar extends Animal implements Herbivore {

    public Caterpillar () {
        super(AnimalsAndPlantParam.WEIGHT_OF_CATERPILLAR, AnimalsAndPlantParam.CATERPILLARS_RANGE,
                AnimalsAndPlantParam.CATERPILLARS_SATIETY, AnimalsAndPlantParam.CATERPILLARS_HUNGRY_PER_TIC,
                AnimalsAndPlantParam.CATERPILLARS_CHANCE_OF_REPRODUCTION, AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT,
                AnimalsAndPlantParam.CATERPILLARS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
