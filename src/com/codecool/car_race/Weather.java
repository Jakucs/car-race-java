package com.codecool.car_race;

import com.codecool.car_race.util.RandomHelper;

public class Weather {
    private static int randomPercentage = 30;
    private boolean isRaining;

    public boolean isRaining(){
        return isRaining;
    }

    public Weather(){
        randomize();
    }

    public void randomize(){
        isRaining = RandomHelper.randomRaining(randomPercentage);
    }
}
