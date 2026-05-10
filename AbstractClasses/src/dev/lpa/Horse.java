package dev.lpa;

public class Horse extends Mammals{
    public Horse(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void makeNoise() {
        System.out.println(this.getExplicitType() + " makeNoise neigh");
    }

    @Override
    public void sheedHair() {
        System.out.println(this.getExplicitType() + " sheds hair in spring ");
    }


}
