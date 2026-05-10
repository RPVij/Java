package dev.lpa;

public abstract class ProductForSale {
    protected String type;
    protected double price;
    protected String description;

    public ProductForSale(String description, double price, String type) {
        this.description = description;
        this.price = price;
        this.type = type;
    }

    public double getSalesPrice(int qty){
        return price * qty;
    }

    public void printPricedItem(int qty){
        System.out.printf("%2d qty as $%8.2f each, %-15s %-35s %n", qty, price, type, description);
    }

    public abstract void showDetails();
}
