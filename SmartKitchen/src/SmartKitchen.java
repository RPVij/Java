import java.sql.Ref;

public class SmartKitchen {
    private Refrigerator iceBox;
    private DishWasher dishWasher;
    private CoffeeMaker brewMaker;

    public SmartKitchen() {
        this.iceBox = new Refrigerator();
        this.dishWasher = new DishWasher();
        this.brewMaker = new  CoffeeMaker();
    }

//    public Refrigerator getIceBox() {
//        return iceBox;
//    }
//
//    public DishWasher getDishWasher() {
//        return dishWasher;
//    }
//
//    public CoffeeMaker getBrewMaker() {
//        return brewMaker;
//    }

    public void setKitchenState(boolean coffeeFlag, boolean fridgeFlag, boolean dishWasherFlag){
        brewMaker.setHasWorkToDo(coffeeFlag);
        dishWasher.setHasWorkToDo(dishWasherFlag);
        iceBox.setHasWorkToDo(fridgeFlag);
    }

    public void doKitchenWork(){
        brewMaker.brewCoffee();
        dishWasher.doDishes();
        iceBox.orderFood();
    }
}

class Refrigerator{
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void orderFood(){
        if(this.hasWorkToDo){
            System.out.println("Ordering food...");
            this.hasWorkToDo = false;
        }
    }
}

class DishWasher{
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void doDishes(){
        if(this.hasWorkToDo){
            System.out.println("Utensils have been cleaned");
            this.hasWorkToDo = false;
        }
    }
}

class CoffeeMaker{
    private boolean hasWorkToDo;

    public void setHasWorkToDo(boolean hasWorkToDo) {
        this.hasWorkToDo = hasWorkToDo;
    }

    public void brewCoffee(){
        if(this.hasWorkToDo){
            System.out.println("Brewing Coffee ...");
            this.hasWorkToDo = false;
        }
    }
}