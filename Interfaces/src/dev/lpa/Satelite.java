package dev.lpa;

public class Satelite implements orbitEarth{

    FlightStages stage = FlightStages.GROUNDED;

    @Override
    public void achiveOrbit() {
        transition("Orbit Achieved!");
    }

    @Override
    public void takeOff() {
        transition("Taking Off");
    }

    @Override
    public void fly() {
        achiveOrbit();
        transition("Data collection while orbiting");
    }

    @Override
    public void land() {
        transition("Landing");
    }

    @Override
    public void track() {
        transition("Tracking for " + stage);
    }

    public void transition(String description){
        System.out.println(description);
        stage = transition(stage);
        stage.track();
    }
}
