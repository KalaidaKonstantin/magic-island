package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Deer extends Animal implements Herbivore {

    public Deer () {
        super(AnimalsAndPlantParam.WEIGHT_OF_DEER, AnimalsAndPlantParam.DEERS_RANGE, AnimalsAndPlantParam.DEERS_SATIETY,
                AnimalsAndPlantParam.DEERS_HUNGRY_PER_TIC, AnimalsAndPlantParam.DEERS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT, AnimalsAndPlantParam.DEERS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
