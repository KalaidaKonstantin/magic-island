package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.model.Location;
import com.javarush.kalaida.island.model.Plant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface Herbivore {

     Logger logger = LoggerFactory.getLogger(Herbivore.class);
    public default void eat(Location location, Animal animal) {
        if (!animal.isAlive()) {
            return;
        }

        for (Plant plant : location.getPlants()) {
            if (animal.getSatiety()<animal.getMaxSatiety() && location.getPlants().isEmpty()) {
                if (plant.isAlive()) {
                    location.removePlant();
                    plant.die();
                    animal.setSatiety(Math.min(animal.getMaxSatiety(), animal.getSatiety() + plant.getWeight()));
                    //logger.info( animal.getClass().getName() +" съел растение");
                }
            } else {
                //logger.info(animal.getClass().getSimpleName()+" сыт(а)");
                break;
            }
        }
        /*while (animal.getSatiety()<animal.getMaxSatiety()) {
            Plant plant = location.removePlant(location.getPlants());
            if (plant != null) {
                animal.setSatiety(animal.getSatiety() + plant.getWeight());
                //log.debug("Кролик съел растение");
            } else break;
        }*/

    }
}
