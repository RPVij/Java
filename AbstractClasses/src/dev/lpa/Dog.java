package dev.lpa;

import java.util.Objects;

public class Dog extends Mammals {

    public Dog(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void makeNoise() {
        if(type.equals("wolf")){
            System.out.println(getExplicitType()+" Howling! ");
        } else{
            System.out.println(this.getExplicitType() + " Woof! ");
        }
    }

    @Override
    public void move(String speed) {
        if(speed.equals("slow")){
            System.out.println("Dog Walking");
        } else {
            System.out.println("Dog Running");
        }
    }

    @Override
    public void sheedHair() {
        System.out.println(this.getExplicitType() + " sheds hair in summer ");
    }
}
