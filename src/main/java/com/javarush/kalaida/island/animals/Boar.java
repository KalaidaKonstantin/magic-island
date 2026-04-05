package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Boar extends Animal implements Herbivore, Predator {

    public Boar() {
        super(AnimalsAndPlantParam.WEIGHT_OF_BOAR, AnimalsAndPlantParam.BOARS_RANGE, AnimalsAndPlantParam.BOARS_SATIETY,
                AnimalsAndPlantParam.BOARS_HUNGRY_PER_TIC, AnimalsAndPlantParam.BOARS_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.BOARS_SUCCESS_OF_HUNT, AnimalsAndPlantParam.BOARS_MAX_CAPACITY_ON_LOCATION);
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
