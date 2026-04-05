package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.model.Location;

import java.util.Map;

public class Buffalo extends Animal implements Herbivore {

   public Buffalo () {
       super(AnimalsAndPlantParam.WEIGHT_OF_BUFFALO, AnimalsAndPlantParam.BUFFALOS_RANGE,
               AnimalsAndPlantParam.BUFFALOS_SATIETY, AnimalsAndPlantParam.BUFFALOS_HUNGRY_PER_TIC,
               AnimalsAndPlantParam.BUFFALOS_CHANCE_OF_REPRODUCTION, AnimalsAndPlantParam.HERBIVORE_SUCCESS_OF_HUNT,
               AnimalsAndPlantParam.BUFFALOS_MAX_CAPACITY_ON_LOCATION);
   }



    @Override
    public void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        Herbivore.super.eat(location, animal);
    }
}
