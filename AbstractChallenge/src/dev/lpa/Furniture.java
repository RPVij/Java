package dev.lpa;

public class Furniture extends ProductForSale {

    public Furniture(String description, double price, String type) {
        super(description, price, type);
    }

    @Override
    public void showDetails() {
        System.out.println("This " + type + " was manufactured in North America");
        System.out.printf("The price of the piece is $%6.2f %n", price);
        System.out.println(description);
    }
}
