package com.codecool.car_race;

import com.codecool.car_race.vehicles.Car;
import com.codecool.car_race.vehicles.Motorcycle;
import com.codecool.car_race.vehicles.Truck;
import com.codecool.car_race.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Race {
    List<Vehicle> vehicles = new ArrayList<>();
    private static int ROUNDS_OF_RACE = 50;

    public void registerRacer(Vehicle racer) {
        vehicles.add(racer);
    }

    public void simulateRace() {
        for(int i = 0; i < ROUNDS_OF_RACE; i++){
            for(Vehicle vehicle : vehicles){
                vehicle.prepareForLap();
                vehicle.useMoveForAnHour();
                System.out.println("vehicle " + vehicle);
            }
        }
    }

    public void printRaceResults(){
        System.out.println("START");
    }








/*    LinkedList<Vehicle> vehicles = new LinkedList<>();
    private static int ROUNDS_OF_RACE = 50;
    Weather weather = new Weather();

    public void registerRacer(Vehicle racer) {
        vehicles.add(racer);
    }

    public boolean isRaining(){
        return weather.isRaining();
    }
    *//**
     * Simulates the passing of time by advancing the weather and
     * moving the vehicles for the duration of a whole race.
     *//*
    public void simulateRace() {
        for(int i = 0; i < ROUNDS_OF_RACE; i++){
            weather.randomize();
            for(Vehicle vehicle : vehicles){
                vehicle.prepareForLap(this);
                vehicle.moveForAnHour();
            }
        }
    }

    *//**
     * Prints the state of all vehicles. Called at the end of the
     * race.
     *//*
    public void printRaceResults() {
        System.out.println("Race results");
        vehicles.forEach(v -> System.out.println(v));
        int highestDistanceByCar = 0;
        int highestDistanceByTruck = 0;
        int highestDistanceByMotorcycle = 0;
        Car bestCar = null;
        Truck bestTruck = null;
        Motorcycle bestMotorcycle = null;
        for(Vehicle vehicle : vehicles){
            if(vehicle instanceof Car){
                if(highestDistanceByCar<vehicle.getDistanceTravelled()){
                    highestDistanceByCar = vehicle.getDistanceTravelled();
                    bestCar = (Car) vehicle;
                }
            } else if (vehicle instanceof Truck) {
                if(highestDistanceByTruck<vehicle.getDistanceTravelled()){
                    highestDistanceByTruck = vehicle.getDistanceTravelled();
                    bestTruck = (Truck) vehicle;
                }
            } else if (vehicle instanceof Motorcycle) {
                if(highestDistanceByMotorcycle<vehicle.getDistanceTravelled()){
                    highestDistanceByMotorcycle = vehicle.getDistanceTravelled();
                    bestMotorcycle = (Motorcycle) vehicle;
                }
            }
        }
        System.out.println("best Car: " + bestCar.getName() + " distance: " + highestDistanceByCar);
        System.out.println("best Truck: " + bestTruck.getName() + " distance: " + highestDistanceByTruck);
        System.out.println("best Motorcycle: " + bestMotorcycle.getName() + " distance: " + highestDistanceByMotorcycle);
    }*/



}
