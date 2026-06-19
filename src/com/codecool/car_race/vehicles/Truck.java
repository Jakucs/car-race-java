package com.codecool.car_race.vehicles;

import com.codecool.car_race.Race;
import com.codecool.car_race.Weather;
import com.codecool.car_race.util.RandomHelper;

import static com.codecool.car_race.util.RandomHelper.nextInt;

public class Truck extends Vehicle{

    private static final int NORMAL_SPEED = 100;
    private int truckBrakeDown = 0;

    public Truck(){
        super(Integer.toString(RandomHelper.nextInt(1, 1001)), NORMAL_SPEED);
    }

    @Override
    public void prepareForLap(){
            if(truckBrakeDown==2){
                truckBrakeDown=0;
            }
        if(Weather.isRaining() && RandomHelper.truckBrakeDownOrNo()){
            actualSpeed = 0;
            truckBrakeDown++;
        }else{
            actualSpeed = NORMAL_SPEED;
        }
    }








/*    private static final int NORMAL_SPEED = 100;

    public Truck(){
        super(NORMAL_SPEED);
    }


    @Override
    public void prepareForLap(Race race){
        if(race.isRaining()){
            actualSpeed = 0;
        }else{
            actualSpeed = normalSpeed;
        }
    }

    @Override
    public String generateName(){
        return Integer.toString(RandomHelper.nextInt(1, 1001));
    }*/
}