package com.javarush.kalaida.island.model;

public class Plant {

    private final double weight;
    private final int maxPlantCapacity;
    private boolean alive;

    public double getWeight() {
        return weight;
    }

    public boolean isAlive() {
        return alive;
    }

    public void die () {
        alive = false;
    }

    public Plant (double weight, int maxPlantCapacity) {
        this.weight = weight;
        this.maxPlantCapacity = maxPlantCapacity;
        this.alive = true;
    }
}
