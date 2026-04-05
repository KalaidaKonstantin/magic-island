package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class Mouse extends Animal implements Herbivore, Predator {

    public Mouse() {
        super(AnimalsAndPlantParam.WEIGHT_OF_MOUSE, AnimalsAndPlantParam.MOUSES_RANGE, AnimalsAndPlantParam.MOUSES_SATIETY,
                AnimalsAndPlantParam.MOUSES_HUNGRY_PER_TIC, AnimalsAndPlantParam.MOUSES_CHANCE_OF_REPRODUCTION,
                AnimalsAndPlantParam.MOUSES_SUCCESS_OF_HUNT, AnimalsAndPlantParam.MOUSES_MAX_CAPACITY_ON_LOCATION);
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
