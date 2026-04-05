package com.javarush.kalaida.island.simulation;

import com.javarush.kalaida.island.animals.*;
import com.javarush.kalaida.island.config.AnimalsAndPlantParam;
import com.javarush.kalaida.island.config.SimulationConfig;
import com.javarush.kalaida.island.model.InitialService;
import com.javarush.kalaida.island.model.Island;
import com.javarush.kalaida.island.model.Location;
import com.javarush.kalaida.island.model.Plant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Simulation {

    private static final int CORE_POOL_SIZE = 1;
    private static final int THREADS = 10;

    private final Island island;
    private final SimulationConfig config;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(CORE_POOL_SIZE);
    private final ExecutorService workerPool = Executors.newFixedThreadPool(THREADS);
    private volatile boolean running = true;
    private static final Logger logger = LoggerFactory.getLogger(Simulation.class);


    public Simulation (SimulationConfig simulationConfig, Island island) {
        this.island = island;
        this.config = simulationConfig;
    }

    private void tick() {
        for (int y = 0; y < island.getLgth(); y++) {
            for (int x = 0; x < island.getWidht(); x++) {
                Location location = island.getLocation(x, y);
                for (int i = 0; i < config.getPlantsPerCell(); i++) {
                    Plant plant = new Plant(AnimalsAndPlantParam.WEIGHT_OF_PLANT,
                            AnimalsAndPlantParam.PLANTS_MAX_CAPACITY_ON_LOCATION);
                    if ( location.getPlants().size() < AnimalsAndPlantParam.PLANTS_MAX_CAPACITY_ON_LOCATION) {
                        location.addPlant(plant);
                    }
                    else break;
                }
            }
        }

        List<Callable<Void>> tasks = new ArrayList<>();
        for (int y = 0; y < island.getLgth(); y++) {
            for (int x = 0; x < island.getWidht(); x++) {
                Location location = island.getLocation(x, y);
                int finalX = x;
                int finalY = y;
                for (Animal animal : location.getAnimals()) {
                    if (!animal.isAlive()) {
                        continue;
                    }
                    tasks.add(() -> {
                        animal.eat(animal.getCurrentLocation(), animal, animal.getSuccessOfHunt());
                        animal.move(island, finalX, finalY, animal.getRange());
                        animal.reproduce(animal.getCurrentLocation());
                        animal.setSatiety(animal.getSatiety() - animal.getHungryPerOneTic());
                        if (animal.getSatiety() <= 0) {
                            animal.die();
                            animal.getCurrentLocation().removeAnimal(animal);
                        }
                        return null;
                    });
                }

            }
        }

        try {
            List<Future<Void>> futures = workerPool.invokeAll(tasks); // Отправляем действия в пул рабочих потоков
            for (Future<Void> f : futures) {
                f.get();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Так прерван");
        } catch (ExecutionException e) {
            logger.error("Ошибка при выполнении задачи животного", e.getCause());
        }

        printStatistics();

    }

    public void printStatistics() {
        int bears = 0;
        int boas = 0;
        int boars = 0;
        int buffalos = 0;
        int caterpillars = 0;
        int deers = 0;
        int ducks = 0;
        int eagles = 0;
        int foxes = 0;
        int goats = 0;
        int horses = 0;
        int mouses = 0;
        int rabbits = 0;
        int sheeps = 0;
        int wolfs = 0;
        int plants = 0;
        for (int y = 0; y < island.getLgth(); y++) {
            for (int x = 0; x < island.getWidht(); x++) {
                Location location = island.getLocation(x, y);
                for (Animal animal : location.getAnimals()) {
                    if (animal instanceof Bear) bears++;
                    else if (animal instanceof Boa) boas++;
                    else if (animal instanceof Boar) boars++;
                    else if (animal instanceof Buffalo) buffalos++;
                    else if (animal instanceof Caterpillar) caterpillars++;
                    else if (animal instanceof Deer) deers++;
                    else if (animal instanceof Duck) ducks++;
                    else if (animal instanceof Eagle) eagles++;
                    else if (animal instanceof Fox) foxes++;
                    else if (animal instanceof Goat) goats++;
                    else if (animal instanceof Horse) horses++;
                    else if (animal instanceof Mouse) mouses++;
                    else if (animal instanceof Rabbit) rabbits++;
                    else if (animal instanceof Sheep) sheeps++;
                    else if (animal instanceof Wolf) wolfs++;
                }
                plants += location.getPlants().size();
            }
        }
        logger.info("**СТАТИСТИКА**");
        logger.info("Численность животных и растений: Медведи={}, Удавы={}, Кабаны={}, Буйволы={}, Гусеницы={}, Олени={}, Утки={}, Орлы={}, " +
                "Лисицы={}, Козы={}, Лошади={}, Мыши={}, Кролики={}, Овцы={}, Волки={},  Растения={}", bears, boas, boars, buffalos,
                caterpillars, deers, ducks, eagles, foxes, goats, horses, mouses, rabbits, sheeps, wolfs, plants);
    }

    public void start() {
        scheduler.scheduleAtFixedRate(() -> {
            if (running) {
                tick();
            }
        }, 0, config.getTickDurationMs(), TimeUnit.MILLISECONDS);
        logger.info("Симуляция запущена с тактом {} мс", config.getTickDurationMs());
    }

    public void stop() {
        running = false;
        scheduler.shutdown();
        workerPool.shutdown();
        logger.info("Симуляция остановлена!");
    }

}
