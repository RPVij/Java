package dev.lpa;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
//        Dog dog = new Dog("Wolf", "big", 100);
//        Animal animal = new Dog("Wolf", "big", 100);


        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Dog("German Shepherd", "big", 150));
        animals.add(new Fish("Goldfish", "small", 1));
        animals.add(new Fish("Barracuda", "big", 75));
        animals.add(new Dog("Pug", "small", 20));
        animals.add(new Horse("Horse type", "big", 1000));
        for(Animal animal: animals){
            doAnimalStuff(animal);
            if(animal instanceof Mammals mammal){
                mammal.sheedHair();
            }
        }
    }

    private static void doAnimalStuff(Animal animal) {
        animal.makeNoise();
        animal.move("slow");
    }
}
