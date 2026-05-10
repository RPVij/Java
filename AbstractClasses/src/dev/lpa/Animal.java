package dev.lpa;

abstract class Mammals extends Animal{
    public Mammals(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed){
        System.out.println(this.getExplicitType() + " moves " + speed);
    }

    abstract public void sheedHair();
}

public abstract class Animal {
    protected String type;
    private String size;
    private double weight;

    public Animal(String type, String size, double weight) {
        this.size = size;
        this.type = type;
        this.weight = weight;
    }

    public abstract void move(String speed);
    public abstract void makeNoise();

    public final String getExplicitType(){
        return this.getClass().getSimpleName() + "(" + this.type + ")";
    }
}
