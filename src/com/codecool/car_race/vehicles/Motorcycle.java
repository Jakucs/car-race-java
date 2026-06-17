package com.codecool.car_race.vehicles;

import com.codecool.car_race.Race;
import com.codecool.car_race.util.RandomHelper;

public class Motorcycle extends Vehicle{
    private static int motorcycleNumber = 1;
    private static final int NORMAL_SPEED = 100;

    public Motorcycle(){
        super(NORMAL_SPEED);
    }

    @Override
    public void prepareForLap(Race race) {
        if(race.isRaining()){
            actualSpeed = (int) (NORMAL_SPEED*0.8);
        }else {
            actualSpeed = NORMAL_SPEED;
        }
    }

    @Override
    public String generateName(){
        return Integer.toString(RandomHelper.nextInt(1, 1001));
    }




}