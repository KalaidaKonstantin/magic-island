package com.javarush.kalaida.island;

import com.javarush.kalaida.island.config.SimulationConfig;
import com.javarush.kalaida.island.model.InitialService;
import com.javarush.kalaida.island.model.Island;
import com.javarush.kalaida.island.simulation.Simulation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    static void main() {
        Island magicIsland = new Island(5,5);
        SimulationConfig simulationConfig = new SimulationConfig.SimulationConfigBuilder(magicIsland.getWidht(),
                magicIsland.getLgth(), 500)
                .initialBear(5)
                .initialBoa(10)
                .initialBoar(10)
                .initialBuffalo(5)
                .initialCaterpillar(200)
                .initialDeer(5)
                .initialDuck(20)
                .initialEagle(15)
                .initialFox(15)
                .initialGoat(15)
                .initialHorse(10)
                .initialMouse(500)
                .initialRabbit(500)
                .initialSheep(50)
                .initialWolf(25)
                .initialPlantOnLocation(200)
                .plantsPerCell(2000)
                .build();
        InitialService initialService = new InitialService(magicIsland, simulationConfig);
        initialService.initialisation();
        Simulation simulation = new Simulation(simulationConfig, magicIsland);

        logger.info("Начальное состояние острова.");
        simulation.printStatistics();

        simulation.start();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException exc) {
            throw new RuntimeException(exc);
        }
        simulation.stop();
        logger.info("Симуляция острова завершена!");
    }
}
