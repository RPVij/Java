package dev.lpa;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Bird bird = new Bird();
        Animal animal = bird;
        FlightEnabled flier = bird;
        Trackable tracker = bird;

        flying(bird);

        Jet jet = new Jet();
        flying(jet);
        Truck truck = new Truck();
        truck.track();

        List<FlightEnabled> fliers = new LinkedList<>();
        List<FlightEnabled> fliersList = new ArrayList<>();

        trigger(fliers);
        land(fliers);
        fly(fliers);

        trigger(fliersList);
        land(fliersList);
        fly(fliersList);


    }

    private static void trigger(List<FlightEnabled> birds) {
        for (FlightEnabled bird : birds) {
            bird.takeOff();
        }
    }

    private static void land(List<FlightEnabled> birds) {
        for (FlightEnabled bird : birds) {
            bird.land();
        }
    }

    private static void fly(List<FlightEnabled> birds) {
        for (FlightEnabled bird : birds) {
            bird.fly();
        }
    }

    private static void flying(FlightEnabled flier) {
        flier.takeOff();
        flier.fly();
        flier.land();

        if(flier instanceof Trackable trackable){
            trackable.track();
        }
    }
}
