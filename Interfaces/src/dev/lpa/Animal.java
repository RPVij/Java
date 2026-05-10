package dev.lpa;

import java.util.Date;

enum FlightStages implements Trackable {
    GROUNDED, LAUNCH, CRUISE, DATA_COLLECTION;

    public void track(){
        if(this!=GROUNDED){
            System.out.println("Monitoring " + this);
        }
    }

    public FlightStages getNextStage(){
        FlightStages [] allStages = values();
        return allStages[(this.ordinal()+1)%allStages.length];
    }
}

record DragonFly(String name, String type) implements FlightEnabled{

    @Override
    public void takeOff() {

    }

    @Override
    public void fly() {

    }

    @Override
    public void land() {

    }
}

interface orbitEarth extends FlightEnabled, Trackable{
    void achiveOrbit();

    static void log(String description){
        var today = new Date();
        System.out.println(today + ": " + description);
    }

    private void logStage(FlightStages stage, String description){
        description = stage + ": " + description;
        log(description);
    }

    @Override
    default FlightStages transition(FlightStages stage){
        FlightStages nextStage = FlightEnabled.super.transition(stage);
        logStage(stage, "Begining Transition to " + nextStage);
        return nextStage;
    }

}

interface FlightEnabled{
    public static final double MILES_TO_KM = 1.60934;

    double KM_TO_MILES = 0.621371;

    void takeOff();
    void fly();
    void land();

    default FlightStages transition(FlightStages stage){
        FlightStages nextStage = stage.getNextStage();
        System.out.println("Transitioning from "+stage+"  to"+nextStage);
        return nextStage;
    }
}

interface Trackable{
    void track();
}

public abstract class Animal {
    public abstract void move();
}
