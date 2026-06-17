package com.codecool.car_race;

import com.codecool.car_race.vehicles.Car;
import com.codecool.car_race.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Race {
    LinkedList<Vehicle> vehicles = new LinkedList<>();
    private static int ROUNDS_OF_RACE = 50;
    Weather weather = new Weather();

    public void registerRacer(Vehicle racer) {
        vehicles.add(racer);
    }

    public boolean isRaining(){
        return weather.isRaining();
    }
    /**
     * Simulates the passing of time by advancing the weather and
     * moving the vehicles for the duration of a whole race.
     */
    public void simulateRace() {
        for(int i = 0; i < ROUNDS_OF_RACE; i++){
            weather.randomize();
            for(Vehicle vehicle : vehicles){
                vehicle.prepareForLap(this);
                vehicle.moveForAnHour();
            }
        }
    }

    /**
     * Prints the state of all vehicles. Called at the end of the
     * race.
     */
    public void printRaceResults() {
        System.out.println("Race results");
        vehicles.forEach(v -> System.out.println(v));
    }



}
