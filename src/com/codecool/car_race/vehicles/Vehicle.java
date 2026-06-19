package com.codecool.car_race.vehicles;

import com.codecool.car_race.Race;
import com.codecool.car_race.util.RandomHelper;

public abstract class Vehicle {

    private final String name;
    private int normalSpeed;
    protected double actualSpeed;
    private int distanceTravelled = 0;
    protected void moveForAnHour(){
        distanceTravelled+=actualSpeed;
    }
    public abstract void prepareForLap();

    public Vehicle(String name, int normalSpeed){
        this.name = name;
        this.normalSpeed = normalSpeed;
    }

    public void useMoveForAnHour(){
         moveForAnHour();
    }



















    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{")
                .append("distance travelled: ")
                .append(distanceTravelled)
                .append(", ")
                .append("type: ")
                .append(getClass().getSimpleName())
                .append(", ")
                .append("name: ")
                .append(name)
                .append("}");
        return sb.toString();
    }

















/*    protected final String name;
    protected final int normalSpeed;
    protected int actualSpeed;
    protected int distanceTravelled = 0;
    public abstract void prepareForLap(Race race);
    public final void moveForAnHour() {
        distanceTravelled += actualSpeed;
    }

    public Vehicle(int normalSpeed){
            this.name = generateName();
            this.normalSpeed = normalSpeed;
    }

    public String getName(){
        return name;
    }

    public String generateRandomName(){
        return RandomHelper.generateName();
    }

    public int getDistanceTravelled(){
        return distanceTravelled;
    }

    protected abstract String generateName();*/

}