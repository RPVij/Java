package dev.lpa;

public class ArtObject extends ProductForSale{

    public ArtObject(String description, double price, String type) {
        super(description, price, type);
    }

    @Override
    public void showDetails() {
        System.out.println("This " + type + " is a beautiful reproduction");
        System.out.printf("The price of the piece is $%6.2f %n", price);
        System.out.println(description);
    }
}
