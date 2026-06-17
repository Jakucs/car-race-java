package com.codecool.car_race.util;

import java.util.Random;

public class RandomHelper {
    public static int nextInt(int upper, int lower){
        Random random = new Random();
        return random.nextInt(upper, lower);
    }

    public static boolean randomRaining(int percentage) {
        Random random = new Random();
        if(random.nextInt(1, 101) < percentage){
            return true;
        }
        return false;
    }

    private static final String[] POSSIBLE_FIRSTNAMES = {
            "Epiphany",
            "Parallel",
            "Blitz",
            "Eos",
            "Evolution",
            "Wolf",
            "Union",
            "Empyrean",
            "Curiosity",
            "Gallop"
    };

    private static final String[] POSSIBLE_LASTNAMES = {
            "Aurora",
            "Vortex",
            "Nebula",
            "Phoenix",
            "Zenith",
            "Nova",
            "Titan",
            "Mirage",
            "Voyager",
            "Odyssey"
    };

    public static String generateName() {
        Random random = new Random();
        String name = POSSIBLE_FIRSTNAMES[random.nextInt(0, POSSIBLE_FIRSTNAMES.length)]
                + " " + POSSIBLE_LASTNAMES[random.nextInt(0, POSSIBLE_LASTNAMES.length)];
        return name;
    };

    public static boolean eventWithChance(int chance) {
        Random random = new Random();
        return random.nextInt(100) < chance;
    }
}
