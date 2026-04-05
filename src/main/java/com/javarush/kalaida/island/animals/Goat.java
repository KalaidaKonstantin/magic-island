package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Goat extends Animal implements Herbivore {

    public Goat () {
        super(AnimalsAndPlantParam.WEIGHT_OF_GOAT, AnimalsAndPlantParam.GOATS_RANGE, AnimalsAndPlantParam.GOATS_SATIETY,
                AnimalsAndPlantParam.GOATS_HUNGRY_PER_TIC, AnimalsAndPlantParam.GOATS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT, AnimalsAndPlantParam.GOATS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
