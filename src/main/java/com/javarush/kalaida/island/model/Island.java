package com.javarush.kalaida.island.model;

public class Island {
    private final int lgth;
    private final int widht;

    private final Location locations[][];

    public Island (int lgth, int widht){
        this.lgth = lgth;
        this.widht = widht;
        locations = new Location[this.lgth][this.widht];
        for (int i = 0; i <lgth ; i++) {
            for (int j = 0; j <widht ; j++) {
                locations[i][j] = new Location();
            }
        }
    }

    public Location getLocation(int x, int y) {
        if (x < 0 || x >= this.lgth || y < 0 || y >= this.widht){
            throw new IllegalArgumentException("Координаты выходят за размеры острова");
        }
        return locations[x][y];
    }

    public int getLgth() {
        return lgth;
    }

    public int getWidht() {
        return widht;
    }
}
