package com.javarush.kalaida.island.model;

import com.javarush.kalaida.island.animals.Animal;


import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Location {

    private final List<Animal> animals = new CopyOnWriteArrayList<>(); // многопоточность (1)
    private final List <Plant> plants = new CopyOnWriteArrayList<>();

    public void addAnimal(Animal animal) {
    animals.add(animal);
    animal.setCurrentLocation(this);
}

public void removeAnimal (Animal animal) {
    animals.remove(animal);
}

public void addPlant (Plant plant) {
    plants.add(plant);
}

public Plant removePlant () {
    synchronized (plants) {
        if (!plants.isEmpty()) {
            return plants.removeLast();
        }
        return null;
    }
}

    public List <Animal> getAnimals() {
        return animals;
    }

    public List <Plant> getPlants() {
        return plants;
    }
}
