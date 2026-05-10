package dev.lpa;

public class Bird extends Animal implements FlightEnabled, Trackable{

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
    public void move() {
        System.out.println(this.getClass().getSimpleName()+" moving");

    }

    @Override
    public void track() {
        System.out.println(this.getClass().getSimpleName()+" tracking");
    }

}
