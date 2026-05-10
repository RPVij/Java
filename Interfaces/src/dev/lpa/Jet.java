package dev.lpa;

public class Jet implements FlightEnabled, Trackable{
    @Override
    public void takeOff() {
        System.out.println(this.getClass().getSimpleName()+ " taking off.");
    }

    @Override
    public void fly() {
        System.out.println(this.getClass().getSimpleName()+" is flying.");
    }

    @Override
    public void land() {
        System.out.println(this.getClass().getSimpleName()+" is landing.");
    }

    @Override
    public void track() {
        System.out.println(this.getClass().getSimpleName()+" tracking");
    }
    @Override
    public FlightStages transition(FlightStages stage) {
        System.out.println(this.getClass().getSimpleName()+" is transitioning.");
        return FlightEnabled.super.transition(stage);
    }
}
