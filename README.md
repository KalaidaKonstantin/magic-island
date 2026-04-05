# Магический остров

//Use case : Создание острова с изменяемыми параметрами, а также с симуляцией поведения животных и растений, 
обитающих на нем.



## Возможности проекта

- создание острова с изменяемыми размерами;
- имеются разные типы животных (с уникальными характеристиками), которые взаимодействуют между собой;
- животные могут: передвигаться по карте; питаться травой или другими животными, в зависимости от их предпочтений; 
размножаться;
- изменение длительности и такта симуляции.


## Содержимое проекта

#### 1. animal - пакет с классами и интерфейсами животных

[Animal.java](src/main/java/com/javarush/kalaida/island/animals/Animal.java) - абстрактный класс, описывающий поведение животного

[Bear.java](src/main/java/com/javarush/kalaida/island/animals/Bear.java) - Медведь (Хищник)

[Boa.java](src/main/java/com/javarush/kalaida/island/animals/Boa.java) - Удав (Хищник)

[Boar.java](src/main/java/com/javarush/kalaida/island/animals/Boar.java) - Кабан (Всеядное животное)

[Buffalo.java](src/main/java/com/javarush/kalaida/island/animals/Buffalo.java) - Буйвол (Травоядное)

[Caterpillar.java](src/main/java/com/javarush/kalaida/island/animals/Caterpillar.java) - Гусеница (Травоядное)

[Deer.java](src/main/java/com/javarush/kalaida/island/animals/Deer.java) - Олень (Травоядное)

[Duck.java](src/main/java/com/javarush/kalaida/island/animals/Duck.java) - Утка (Всеядное)

[Eagle.java](src/main/java/com/javarush/kalaida/island/animals/Eagle.java) - Орел (Хищник)

[Fox.java](src/main/java/com/javarush/kalaida/island/animals/Fox.java) - Лиса (Хищник)

[Goat.java](src/main/java/com/javarush/kalaida/island/animals/Goat.java) - Коза (Травоядное)

[Horse.java](src/main/java/com/javarush/kalaida/island/animals/Horse.java) - Лошадь (Травоядное)

[Mouse.java](src/main/java/com/javarush/kalaida/island/animals/Mouse.java) - Мышь (Всеядное)

[Rabbit.java](src/main/java/com/javarush/kalaida/island/animals/Rabbit.java) - Кролик (Травоядное)

[Sheep.java](src/main/java/com/javarush/kalaida/island/animals/Sheep.java) - Овца (Травоядное)

[Wolf.java](src/main/java/com/javarush/kalaida/island/animals/Wolf.java) - Волк (Хищник)

[Herbivore.java](src/main/java/com/javarush/kalaida/island/animals/Herbivore.java) - Интерфейс, описывающий питание травоядных животных

[Predator.java](src/main/java/com/javarush/kalaida/island/animals/Predator.java) - Интерфейс, описывающий питание хищников

#### 2. config - пакет, содержащий конфигурацию всего приложения

[AnimalsAndPlantParam.java](src/main/java/com/javarush/kalaida/island/config/AnimalsAndPlantParam.java) - класс содержащий характеристика каждого животного и растений

[SimulationConfig.java](src/main/java/com/javarush/kalaida/island/config/SimulationConfig.java) - конфигурация для многопоточной симуляции острова

#### 3. Model - модель данных

[InitialService.java](src/main/java/com/javarush/kalaida/island/model/InitialService.java) - класс, описывающий инициализацию животных и растений на локациях острова

[Island.java](src/main/java/com/javarush/kalaida/island/model/Island.java) - Остров - двумерный массив клеток Location

[Location.java](src/main/java/com/javarush/kalaida/island/model/Location.java) - клетка (локация), которая содержит списки животных и растений

[Plant.java](src/main/java/com/javarush/kalaida/island/model/Plant.java) - Растение

#### 4. simulation - пакет, содержащий логику симуляции

[Simulation.java](src/main/java/com/javarush/kalaida/island/simulation/Simulation.java) - многопоточная симуляция приложения

#### 5. App - главный класс (точка входа)

[App.java](src/main/java/com/javarush/kalaida/island/App.java)