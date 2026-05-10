package dev.lpa;

public class Test {
    public static void main(String[] args) {
//        inFlight(new Jet());
//        orbitEarth.log("Hello World");
        orbit(new Satelite());
    }

    private static void inFlight(FlightEnabled flier){
        flier.takeOff();
        flier.transition(FlightStages.LAUNCH);
        flier.fly();
        if(flier instanceof Trackable tracked){
            tracked.track();
        }
        flier.land();
    }

    private static void orbit(orbitEarth flier){
        flier.takeOff();
        flier.fly();
        flier.land();
    }
}
