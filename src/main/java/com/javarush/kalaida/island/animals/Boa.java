package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Boa extends Animal implements Predator {

    public Boa() {
        super(AnimalsAndPlantParam.WEIGHT_OF_BOA, AnimalsAndPlantParam.BOAS_RANGE, AnimalsAndPlantParam.BOAS_SATIETY,
                AnimalsAndPlantParam.BOAS_HUNGRY_PER_TIC, AnimalsAndPlantParam.BOAS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.BOAS_SUCCESS_OF_HUNT, AnimalsAndPlantParam.BOAS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Predator.super.eat(location, animal, successOfTheHunt);
    }
}
