package com.javarush.kalaida.island.animals;

import com.javarush.kalaida.island.model.Island;
import com.javarush.kalaida.island.model.Location;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class Animal {

    private final double weight;
    private final int range;
    private final double maxSatiety;
    private double satiety;
    private final double hungryPerOneTic;
    private boolean alive;
    private volatile Location currentLocation;
    private final int chanceOfReproduction;
    private final int maxAnimalCapacity;
    private final Map<Class<? extends Animal>, Integer> successOfHunt;
    private static final Logger logger = LoggerFactory.getLogger(Animal.class);

    public double getMaxSatiety() {
        return maxSatiety;
    }

    public double getWeight() {
        return weight;
    }

    public int getRange() {
        return range;
    }

    public double getSatiety() {
        return satiety;
    }

    public void setSatiety(double satiety) {
        this.satiety = satiety;
    }

    public double getHungryPerOneTic() {
        return hungryPerOneTic;
    }

    public boolean isAlive() {
        return alive;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public int getMaxAnimalCapacity() {
        return maxAnimalCapacity;
    }

    public Map<Class<? extends Animal>, Integer> getSuccessOfHunt() {
        return successOfHunt;
    }

    Animal(double weight, int range, double satiety, double hungryPerOneTic, int chanceOfReproduction,
           Map<Class<? extends Animal>, Integer> successOfHunt, int maxAnimalCapacity) {
        this.weight = weight;
        this.range = range;
        this.maxSatiety = satiety;
        this.satiety = satiety;
        this.hungryPerOneTic = hungryPerOneTic;
        alive = true;
        this.chanceOfReproduction = chanceOfReproduction;
        this.successOfHunt = successOfHunt;
        this.maxAnimalCapacity = maxAnimalCapacity;
    }

    public abstract void eat(Location location, Animal animal, Map<Class<? extends Animal>, Integer> successOfTheHunt);


    public void move(Island island, int positionX, int positionY, int range) {
        if (!alive) {
            return;
        }
        if (currentLocation == null) {
            System.out.println("Животное {} не имеет текущей локации. Перемещение не возможно!");
            return;
        }

        int newX = positionX;
        int newY = positionY;

        boolean isPosition = true;
        for (int i = 0; i < range; i++) {
            while (isPosition) {

                int route = ThreadLocalRandom.current().nextInt(4);

                //вверх

                switch (route) {
                    case 0:
                        if (positionY != island.getLgth() - 1 && !isLocationAnimalCapacityIsFull(island.getLocation(newX,positionY+1))) {
                            newY = positionY + 1;
                            isPosition = false;
                            break;
                        }
                    case 1:
                        if (positionY != 0 && !isLocationAnimalCapacityIsFull(island.getLocation(newX,positionY-1))) {
                            newY = positionY - 1;
                            isPosition = false;
                            break;
                        }
                    case 2:
                        if (positionX!=island.getWidht()-1 && !isLocationAnimalCapacityIsFull(island.getLocation(positionX+1,newY))) {
                            newX = positionX+1;
                            isPosition=false;
                            break;
                        }
                    case 3:
                        if (positionX!=0 && !isLocationAnimalCapacityIsFull(island.getLocation(positionX-1,newY))) {
                            newX = positionX - 1;
                            isPosition = false;
                            break;
                        }
                }
            }
        }
    }

    public long countingAnimalsOnLocation (Location location) {
        long sameSpeciesCount = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a != this && a.isAlive())
                .count();
        return sameSpeciesCount;
    }

    public void reproduce(Location location) {
        if (!alive) {
            return;
        }

        long countingAnimals = this.countingAnimalsOnLocation(location);

        if (countingAnimals > 0 && ThreadLocalRandom.current().nextInt(100) < chanceOfReproduction &&
                countingAnimals < this.getMaxAnimalCapacity() && (countingAnimals+1) %2 == 0 ) {
            try {
                Animal baby = this.getClass().getDeclaredConstructor().newInstance();
                baby.setSatiety(baby.getMaxSatiety() / 2);
                location.addAnimal(baby);
                logger.info("Родилось животное {}", baby.getClass().getSimpleName());
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                logger.error("Ошибка при создании нового животного!");
                throw new RuntimeException(e);
            }
        }
    }

    public boolean isLocationAnimalCapacityIsFull (Location location) {

        long countingAnimals = this.countingAnimalsOnLocation(location);
        if (countingAnimals < maxAnimalCapacity) {
            return false;
        } else return true;
    }

    public void die () {
        alive=false;
    }
}
