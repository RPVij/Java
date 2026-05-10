package dev.lpa;

public class Fish extends Animal {
    public Fish(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void makeNoise() {
        if(type.equals("goldfish")){
            System.out.println("Swish");
        } else System.out.println("Splash");
    }

    @Override
    public void move(String speed) {
        if(speed.equals("slow")) {
            System.out.println(getExplicitType() + " lazily swimming");
        } else{
            System.out.println(getExplicitType() + " darting frantically");
        }
    }
}
