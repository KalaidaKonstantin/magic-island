package com.javarush.kalaida.island.model;

import com.javarush.kalaida.island.animals.*;
import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.config.SimulationConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class InitialService {

    private final Island island;
    private final SimulationConfig simulationConfig;
    private final Map<Class<? extends Animal>, Integer> animalPopulation;
    private static final Logger logger = LoggerFactory.getLogger(InitialService.class);

    public InitialService(Island island, SimulationConfig simulationConfig) {
        this.island = island;
        this.simulationConfig = simulationConfig;
        animalPopulation = new HashMap<>(Map.of(Bear.class, simulationConfig.getInitialBear(),
                Boa.class, simulationConfig.getInitialBoa(), Boar.class, simulationConfig.getInitialBoar(),
                Buffalo.class, simulationConfig.getInitialBuffalo(),
                Caterpillar.class, simulationConfig.getInitialCaterpillar(),
                Deer.class, simulationConfig.getInitialDeer(), Duck.class, simulationConfig.getInitialDuck(),
                Eagle.class, simulationConfig.getInitialEagle(), Fox.class, simulationConfig.getInitialFox(),
                Goat.class, simulationConfig.getInitialGoat()));
        animalPopulation.put(Horse.class, simulationConfig.getInitialHorse());
        animalPopulation.put(Mouse.class, simulationConfig.getInitialMouse());
        animalPopulation.put(Rabbit.class, simulationConfig.getInitialRabbit());
        animalPopulation.put(Sheep.class, simulationConfig.getInitialSheep());
        animalPopulation.put(Wolf.class, simulationConfig.getInitialWolf());

    }

    public void initialisation() {

        for (Class<? extends Animal> animal : animalPopulation.keySet()) {
            for (int i = 0; i < animalPopulation.get(animal); i++) {
                int x = ThreadLocalRandom.current().nextInt(simulationConfig.getIslandWidth());
                int y = ThreadLocalRandom.current().nextInt(simulationConfig.getIslandHeight());
                try {
                    Animal newAnimal = animal.getDeclaredConstructor().newInstance();
                    if (!newAnimal.isLocationAnimalCapacityIsFull(island.getLocation(x, y))) {
                        island.getLocation(x, y).addAnimal(newAnimal);
                    }
                } catch (NoSuchMethodException exc) {
                    logger.error("Возникла ошибка при создании животного. Конструктор не существует");
                } catch (InstantiationException exc) {
                    logger.error("Возникла ошибка при создании животного. " +
                            "В классе отсутствует конструктор без параметров");
                } catch (IllegalAccessException exc) {
                    logger.error("Конструктор недоступен");
                } catch (InvocationTargetException exc) {
                    logger.error("Возникла ошибка при создании животного. В конструкторе возникла ошибка");
                }

            }
        }
            for (int y = 0; y < island.getLgth(); y++) {
                for (int x = 0; x < island.getWidht(); x++) {
                    Location location = island.getLocation(x, y);
                    for (int j = 0; j < simulationConfig.getInitialPlantOnLocation(); j++) {
                        location.addPlant(new Plant(AnimalsAndPlantParam.WEIGHT_OF_PLANT, AnimalsAndPlantParam.PLANTS_MAX_CAPACITY_ON_LOCATION));
                    }
                }
            }

            logger.info("Инициализация завершена. Животные и растения успешно добавлены на локации острова");
        }
    }

