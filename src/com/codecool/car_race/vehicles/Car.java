package com.codecool.car_race.vehicles;

import com.codecool.car_race.Race;
import com.codecool.car_race.Weather;
import com.codecool.car_race.util.RandomHelper;

public class Car extends Vehicle{
    private static int NORMAL_SPEED = 100;

    public Car(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap(Race race){
        if(race.isRaining()){
            actualSpeed = (int) (NORMAL_SPEED * 0.5);
        }else{
            actualSpeed = NORMAL_SPEED;
        }
    }

    @Override
    public String generateName(){
        return Integer.toString(RandomHelper.nextInt(1, 1001));
    }

}
