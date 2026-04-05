package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Duck extends Animal implements Herbivore, Predator {

    public Duck () {
        super(AnimalsAndPlantParam.WEIGHT_OF_DUCK, AnimalsAndPlantParam.DUCKS_RANGE, AnimalsAndPlantParam.DUCKS_SATIETY,
                AnimalsAndPlantParam.DUCKS_HUNGRY_PER_TIC, AnimalsAndPlantParam.DUCKS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.DUCKS_SUCCESS_OF_HUNT, AnimalsAndPlantParam.DUCKS_MAX_CAPACITY_ON_LOCATION);
    }


    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {

        int choise = ThreadLocalRandom.current().nextInt(2);

        switch (choise) {

            case 0:
                Herbivore.super.eat(location, animal);
                break;

            case 1:
                Predator.super.eat(location, animal, successOfTheHunt);
                break;
        }
    }
}
