package com.javarush.kalaida.island.config;

import com.javarush.kalaida.island.animals.*;

import java.util.Map;

public final class AnimalsAndPlantParam {

    public static final double WEIGHT_OF_BEAR = 500;
    public static final int BEARS_RANGE = 2;
    public static final double BEARS_SATIETY = 80;
    public static final double BEARS_HUNGRY_PER_TIC = 8;
    public static final int BEARS_MAX_CAPACITY_ON_LOCATION = 5;
    public static final int BEARS_CHANCE_OF_REPRODUCTION = 30;
    public static  Map<Class<? extends Animal>, Integer> BEARS_SUCCESS_OF_HUNT =Map.of(Boa.class, 80,
            Horse.class, 40, Deer.class, 80, Rabbit.class, 80, Mouse.class, 90, Goat.class, 70,
            Sheep.class, 70, Boar.class, 50, Buffalo.class, 20, Duck.class, 20);

    public static final double WEIGHT_OF_BOA = 15;
    public static final int BOAS_RANGE = 1;
    public static final double BOAS_SATIETY = 3;
    public static final double BOAS_HUNGRY_PER_TIC = 0.3;
    public static final int BOAS_MAX_CAPACITY_ON_LOCATION = 30;
    public static final int BOAS_CHANCE_OF_REPRODUCTION = 40;
    public static final Map<Class<? extends Animal>, Integer> BOAS_SUCCESS_OF_HUNT =Map.of(Fox.class, 15,
            Rabbit.class, 20, Mouse.class, 40, Duck.class, 10);

    public static final double WEIGHT_OF_BOAR = 400;
    public static final int BOARS_RANGE = 2;
    public static final double BOARS_SATIETY = 50;
    public static final double BOARS_HUNGRY_PER_TIC = 10;
    public static final int BOARS_MAX_CAPACITY_ON_LOCATION = 50;
    public static final int BOARS_CHANCE_OF_REPRODUCTION = 20;
    public static final Map<Class<? extends Animal>, Integer> BOARS_SUCCESS_OF_HUNT =Map.of(Mouse.class, 50,
            Caterpillar.class, 90);

    public static final double WEIGHT_OF_BUFFALO = 700;
    public static final int BUFFALOS_RANGE = 3;
    public static final double BUFFALOS_SATIETY = 100;
    public static final double BUFFALOS_HUNGRY_PER_TIC = 25;
    public static final int BUFFALOS_MAX_CAPACITY_ON_LOCATION = 10;
    public static final int BUFFALOS_CHANCE_OF_REPRODUCTION = 20;

    public static final double WEIGHT_OF_CATERPILLAR = 0.01;
    public static final int CATERPILLARS_RANGE = 0;
    public static final double CATERPILLARS_SATIETY = 0;
    public static final double CATERPILLARS_HUNGRY_PER_TIC = 0;
    public static final int CATERPILLARS_MAX_CAPACITY_ON_LOCATION = 1000;
    public static final int CATERPILLARS_CHANCE_OF_REPRODUCTION = 70;

    public static final double WEIGHT_OF_DEER = 300;
    public static final int DEERS_RANGE = 4;
    public static final double DEERS_SATIETY = 50;
    public static final double DEERS_HUNGRY_PER_TIC = 10;
    public static final int DEERS_MAX_CAPACITY_ON_LOCATION = 20;
    public static final int DEERS_CHANCE_OF_REPRODUCTION = 25;

    public static final double WEIGHT_OF_DUCK = 1;
    public static final int DUCKS_RANGE = 4;
    public static final double DUCKS_SATIETY = 0.15;
    public static final double DUCKS_HUNGRY_PER_TIC = 0.03;
    public static final int DUCKS_MAX_CAPACITY_ON_LOCATION = 200;
    public static final int DUCKS_CHANCE_OF_REPRODUCTION = 50;
    public static final Map<Class<? extends Animal>, Integer> DUCKS_SUCCESS_OF_HUNT =Map.of(Caterpillar.class, 90);

    public static final double WEIGHT_OF_EAGLE = 6;
    public static final int EAGLES_RANGE = 3;
    public static final double EAGLES_SATIETY = 1;
    public static final double EAGLeS_HUNGRY_PER_TIC = 0.1;
    public static final int EAGLES_MAX_CAPACITY_ON_LOCATION = 20;
    public static final int EAGLES_CHANCE_OF_REPRODUCTION = 35;
    public static final Map<Class<? extends Animal>, Integer> EAGLES_SUCCESS_OF_HUNT =Map.of(Fox.class, 10,
            Rabbit.class, 90, Mouse.class, 90, Duck.class, 80);

    public static final double WEIGHT_OF_FOX = 8;
    public static final int FOXS_RANGE = 2;
    public static final double FOXS_SATIETY = 2;
    public static final double FOXS_HUNGRY_PER_TIC = 0.2;
    public static final int FOXS_MAX_CAPACITY_ON_LOCATION = 30;
    public static final int FOXS_CHANCE_OF_REPRODUCTION = 35;
    public static final Map<Class<? extends Animal>, Integer> FOXS_SUCCESS_OF_HUNT =Map.of(Rabbit.class, 70,
            Mouse.class, 90, Duck.class, 60, Caterpillar.class, 40);

    public static final double WEIGHT_OF_GOAT = 60;
    public static final int GOATS_RANGE = 3;
    public static final double GOATS_SATIETY = 10;
    public static final double GOATS_HUNGRY_PER_TIC = 2;
    public static final int GOATS_MAX_CAPACITY_ON_LOCATION = 140;
    public static final int GOATS_CHANCE_OF_REPRODUCTION = 40;

    public static final double WEIGHT_OF_HORSE = 400;
    public static final int HORSES_RANGE = 4;
    public static final double HORSES_SATIETY = 60;
    public static final double HORSES_HUNGRY_PER_TIC = 12;
    public static final int HORSES_MAX_CAPACITY_ON_LOCATION = 20;
    public static final int HORSES_CHANCE_OF_REPRODUCTION = 30;

    public static final double WEIGHT_OF_MOUSE = 0.05;
    public static final int MOUSES_RANGE = 1;
    public static final double MOUSES_SATIETY = 0.01;
    public static final double MOUSES_HUNGRY_PER_TIC = 0.002;
    public static final int MOUSES_MAX_CAPACITY_ON_LOCATION = 500;
    public static final int MOUSES_CHANCE_OF_REPRODUCTION = 70;
    public static final Map<Class<? extends Animal>, Integer> MOUSES_SUCCESS_OF_HUNT =Map.of(Caterpillar.class, 90);

    public static final double WEIGHT_OF_RABBIT = 2;
    public static final int RABBITS_RANGE = 2;
    public static final double RABBITS_SATIETY = 0.45;
    public static final double RABBITS_HUNGRY_PER_TIC = 0.09;
    public static final int RABBITS_MAX_CAPACITY_ON_LOCATION = 150;
    public static final int RABBITS_CHANCE_OF_REPRODUCTION = 60;

    public static final double WEIGHT_OF_SHEEP = 70;
    public static final int SHEEPS_RANGE = 3;
    public static final double SHEEPS_SATIETY = 15;
    public static final double SHEEPS_HUNGRY_PER_TIC = 3;
    public static final int SHEEPS_MAX_CAPACITY_ON_LOCATION = 140;
    public static final int SHEEPS_CHANCE_OF_REPRODUCTION = 35;

    public static final double WEIGHT_OF_WOLF = 50;
    public static final int WOLFS_RANGE = 3;
    public static final double WOLFS_SATIETY = 8;
    public static final double WOLFS_HUNGRY_PER_TIC = 0.8;
    public static final int WOLFS_MAX_CAPACITY_ON_LOCATION = 30;
    public static final int WOLFS_CHANCE_OF_REPRODUCTION = 30;
    public static final Map<Class<? extends Animal>, Integer> WOLFS_SUCCESS_OF_HUNT =Map.of(Horse.class, 10,
            Deer.class, 15, Rabbit.class, 60, Mouse.class, 80, Goat.class, 60,
            Sheep.class, 70, Boar.class, 15, Buffalo.class, 10, Duck.class, 40);

    public static  Map<Class<? extends Animal>, Integer> HERBIVORE_SUCCESS_OF_HUNT =Map.of(Boa.class, 0);

    public static final double WEIGHT_OF_PLANT = 1;
    public static final int PLANTS_MAX_CAPACITY_ON_LOCATION = 200;

    private AnimalsAndPlantParam () {}
}
