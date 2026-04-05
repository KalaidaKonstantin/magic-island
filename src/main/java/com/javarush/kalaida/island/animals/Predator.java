package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.model.Location;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public interface Predator {

    //public  Map<Class<? extends Animal>, Integer> successOfTheHunt = Map.of();
    Logger logger = LoggerFactory.getLogger(Predator.class);

    public default void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt) {
        // Жив ли объект?
        if (!animal.isAlive()) {
            return;
        }
        for (Animal prey : location.getAnimals()) {
            if (prey == animal || !prey.isAlive()) {
                continue;
            }
            Integer chance =successOfTheHunt.get(prey.getClass());
            if (chance != null && ThreadLocalRandom.current().nextInt(100) < chance) {
                location.removeAnimal(prey);
                prey.die();
                animal.setSatiety(animal.getSatiety()+prey.getWeight());
                animal.setSatiety(Math.min(animal.getMaxSatiety(), animal.getSatiety() + prey.getWeight()));
                logger.info(animal.getClass().getSimpleName() + " съел(а) {}", prey.getClass().getSimpleName());
                break;
            }
        }
        }
}
