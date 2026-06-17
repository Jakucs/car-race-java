package com.codecool.car_race.vehicles;

import com.codecool.car_race.Race;
import com.codecool.car_race.util.RandomHelper;

import static com.codecool.car_race.util.RandomHelper.nextInt;

public class Truck extends Vehicle{
    private static final int NORMAL_SPEED = 100;

    public Truck(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap(Race race){
        
    }

    @Override
    public String generateName(){
        return Integer.toString(RandomHelper.nextInt(1, 1001));
    }
}