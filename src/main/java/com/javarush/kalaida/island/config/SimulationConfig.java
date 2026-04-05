package com.javarush.kalaida.island.config;

public class SimulationConfig {
    private final int islandWidth;
    private final int islandHeight;
    // Популяции
    private final int initialBear;
    private final int initialBoa;
    private final int initialBoar;
    private final int initialBuffalo;
    private final int initialCaterpillar;
    private final int initialDeer;
    private final int initialDuck;
    private final int initialEagle;
    private final int initialFox;
    private final int initialGoat;
    private final int initialHorse;
    private final int initialMouse;
    private final int initialRabbit;
    private final int initialSheep;
    private final int initialWolf;
    private final int initialPlant;
    // Количество растений которые будут добавляться за 1 такт в каждую клетку
    private final int plantsPerCell;
    // Дюрация в мс.
    private final long tickDurationMs;

    private SimulationConfig (SimulationConfigBuilder simulationConfigBuilder) {
        this.initialBear = simulationConfigBuilder.initialBear;
        this.initialBoa = simulationConfigBuilder.initialBoa;
        this.initialBoar = simulationConfigBuilder.initialBoar;
        this.initialBuffalo = simulationConfigBuilder.initialBuffalo;
        this.initialCaterpillar = simulationConfigBuilder.initialCaterpillar;
        this.initialDeer = simulationConfigBuilder.initialDeer;
        this.initialDuck = simulationConfigBuilder.initialDuck;
        this.initialEagle = simulationConfigBuilder.initialEagle;
        this.initialFox = simulationConfigBuilder.initialFox;
        this.initialGoat = simulationConfigBuilder.initialGoat;
        this.initialHorse = simulationConfigBuilder.initialHorse;
        this.initialMouse = simulationConfigBuilder.initialMouse;
        this.initialRabbit = simulationConfigBuilder.initialRabbit;
        this.initialSheep = simulationConfigBuilder.initialSheep;
        this.initialWolf = simulationConfigBuilder.initialWolf;
        this.islandWidth = simulationConfigBuilder.islandWidth;
        this.islandHeight = simulationConfigBuilder.islandHeight;
        this.plantsPerCell = simulationConfigBuilder.plantsPerCell;
        this.tickDurationMs = simulationConfigBuilder.tickDurationMs;
        this.initialPlant = simulationConfigBuilder.initialPlant;
    }

    public static class SimulationConfigBuilder {
        private final int islandWidth;
        private final int islandHeight;
        // Популяции
        private int initialBear;
        private int initialBoa;
        private int initialBoar;
        private int initialBuffalo;
        private int initialCaterpillar;
        private int initialDeer;
        private int initialDuck;
        private int initialEagle;
        private int initialFox;
        private int initialGoat;
        private int initialHorse;
        private int initialMouse;
        private int initialRabbit;
        private int initialSheep;
        private int initialWolf;
        private int initialPlant;
        // Количество растений которые будут добавляться за 1 такт в каждую клетку
        private int plantsPerCell;
        // Дюрация в мс.
        private final long tickDurationMs;

        public SimulationConfigBuilder (int islandWidth, int islandHeight, long tickDurationMs) {
            if (islandWidth <= 0 || islandHeight <= 0){
                throw new IllegalArgumentException("Ширина или высота острова не могут быть меньше или равняться 0");
            }
            this.islandWidth = islandWidth;
            this.islandHeight = islandHeight;
            this.tickDurationMs = tickDurationMs;
        }

        public SimulationConfigBuilder initialBear (int initialBear) {
            if (initialBear < 0){
                throw new IllegalArgumentException("Численность медведей не может быть отрицательной");
            }
            this.initialBear = initialBear;
            return this;
        }

        public SimulationConfigBuilder initialBoa (int initialBoa) {
            if (initialBoa < 0){
                throw new IllegalArgumentException("Численность удавов не может быть отрицательной");
            }
            this.initialBoa = initialBoa;
            return this;
        }

        public SimulationConfigBuilder initialBoar (int initialBoar) {
            if (initialBoar < 0){
                throw new IllegalArgumentException("Численность кабанов не может быть отрицательной");
            }
            this.initialBoar = initialBoar;
            return this;
        }

        public SimulationConfigBuilder initialBuffalo (int initialBuffalo) {
            if (initialBuffalo < 0){
                throw new IllegalArgumentException("Численность буйволов не может быть отрицательной");
            }
            this.initialBuffalo = initialBuffalo;
            return this;
        }

        public SimulationConfigBuilder initialCaterpillar (int initialCaterpillar) {
            if (initialCaterpillar < 0){
                throw new IllegalArgumentException("Численность гусениц не может быть отрицательной");
            }
            this.initialCaterpillar = initialCaterpillar;
            return this;
        }

        public SimulationConfigBuilder initialDeer (int initialDeer) {
            if (initialDeer < 0){
                throw new IllegalArgumentException("Численность оленей не может быть отрицательной");
            }
            this.initialDeer = initialDeer;
            return this;
        }

        public SimulationConfigBuilder initialDuck (int initialDuck) {
            if (initialDuck < 0){
                throw new IllegalArgumentException("Численность уток не может быть отрицательной");
            }
            this.initialDuck = initialDuck;
            return this;
        }

        public SimulationConfigBuilder initialEagle (int initialEagle) {
            if (initialEagle < 0){
                throw new IllegalArgumentException("Численность орлов не может быть отрицательной");
            }
            this.initialEagle = initialEagle;
            return this;
        }

        public SimulationConfigBuilder initialFox (int initialFox) {
            if (initialFox < 0){
                throw new IllegalArgumentException("Численность лисиц не может быть отрицательной");
            }
            this.initialFox = initialFox;
            return this;
        }

        public SimulationConfigBuilder initialGoat (int initialGoat) {
            if (initialGoat < 0){
                throw new IllegalArgumentException("Численность коз не может быть отрицательной");
            }
            this.initialGoat = initialGoat;
            return this;
        }

        public SimulationConfigBuilder initialHorse (int initialHorse) {
            if (initialHorse < 0){
                throw new IllegalArgumentException("Численность лошадей не может быть отрицательной");
            }
            this.initialHorse = initialHorse;
            return this;
        }

        public SimulationConfigBuilder initialMouse (int initialMouse) {
            if (initialMouse < 0){
                throw new IllegalArgumentException("Численность мышей не может быть отрицательной");
            }
            this.initialMouse = initialMouse;
            return this;
        }

        public SimulationConfigBuilder initialRabbit (int initialRabbit) {
            if (initialRabbit < 0){
                throw new IllegalArgumentException("Численность кроликов не может быть отрицательной");
            }
            this.initialRabbit = initialRabbit;
            return this;
        }

        public SimulationConfigBuilder initialSheep (int initialSheep) {
            if (initialSheep < 0){
                throw new IllegalArgumentException("Численность овец не может быть отрицательной");
            }
            this.initialSheep = initialSheep;
            return this;
        }

        public SimulationConfigBuilder initialWolf (int initialWolf) {
            if (initialWolf < 0){
                throw new IllegalArgumentException("Численность волков не может быть отрицательной");
            }
            this.initialWolf = initialWolf;
            return this;
        }

        public SimulationConfigBuilder initialPlantOnLocation (int initialPlant) {
            if (initialPlant < 0){
                throw new IllegalArgumentException("Численность растений не может быть отрицательной");
            }
            if (initialPlant > AnimalsAndPlantParam.PLANTS_MAX_CAPACITY_ON_LOCATION){
                throw new IllegalArgumentException("Заданное количество растений на клетке превышает разрешенное. " +
                        "Максимальное количество растений в клетке = " +
                        AnimalsAndPlantParam.PLANTS_MAX_CAPACITY_ON_LOCATION);
            }
            this.initialPlant = initialPlant;
            return this;
        }

        public SimulationConfigBuilder plantsPerCell (int plantsPerCell) {
            if (plantsPerCell < 0){
                throw new IllegalArgumentException("Прирост растений не может быть отрицательным");
            }
            this.plantsPerCell = plantsPerCell;
            return this;
        }

        public SimulationConfig build (){
            return new SimulationConfig(this);
        }

    }

    public int getIslandWidth() {
        return islandWidth;
    }

    public int getIslandHeight() {
        return islandHeight;
    }

    public int getInitialBear() {
        return initialBear;
    }

    public int getInitialBoa() {
        return initialBoa;
    }

    public int getInitialBoar() {
        return initialBoar;
    }

    public int getInitialBuffalo() {
        return initialBuffalo;
    }

    public int getInitialCaterpillar() {
        return initialCaterpillar;
    }

    public int getInitialDeer() {
        return initialDeer;
    }

    public int getInitialDuck() {
        return initialDuck;
    }

    public int getInitialEagle() {
        return initialEagle;
    }

    public int getInitialFox() {
        return initialFox;
    }

    public int getInitialGoat() {
        return initialGoat;
    }

    public int getInitialHorse() {
        return initialHorse;
    }

    public int getInitialMouse() {
        return initialMouse;
    }

    public int getInitialRabbit() {
        return initialRabbit;
    }

    public int getInitialSheep() {
        return initialSheep;
    }

    public int getInitialWolf() {
        return initialWolf;
    }

    public int getInitialPlantOnLocation() {
        return initialPlant;
    }

    public int getPlantsPerCell() {
        return plantsPerCell;
    }

    public long getTickDurationMs() {
        return tickDurationMs;
    }
}
