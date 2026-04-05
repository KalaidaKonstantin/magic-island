package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Wolf extends Animal implements Predator {

    public Wolf () {
        super(AnimalsAndPlantParam.WEIGHT_OF_WOLF, AnimalsAndPlantParam.WOLFS_RANGE, AnimalsAndPlantParam.WOLFS_SATIETY,
                AnimalsAndPlantParam.WOLFS_HUNGRY_PER_TIC, AnimalsAndPlantParam.WOLFS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.WOLFS_SUCCESS_OF_HUNT, AnimalsAndPlantParam.WOLFS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Predator.super.eat(location, animal, successOfTheHunt);
    }
}
