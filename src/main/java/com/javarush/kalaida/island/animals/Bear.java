package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;



public class Bear extends Animal implements Predator {



    public Bear() {
    super(AnimalsAndPlantParam.WEIGHT_OF_BEAR, AnimalsAndPlantParam.BEARS_RANGE, AnimalsAndPlantParam.BEARS_SATIETY,
            AnimalsAndPlantParam.BEARS_HUNGRY_PER_TIC, AnimalsAndPlantParam.BEARS_CHANCE_OF_REPRODUCTION,
            AnimalsAndPlantParam.BEARS_SUCCESS_OF_HUNT, AnimalsAndPlantParam.BEARS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Predator.super.eat(location, animal, successOfTheHunt);
    }

    }

