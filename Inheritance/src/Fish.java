public class Fish extends Animal{
    private int gills;
    private int fins;

    public Fish(String type, double weight, int gills, int fins) {
        super(type, "small", weight);
        this.gills = gills;
        this.fins = fins;
    }

    private void moveMuscles() {
        System.out.println("Fish move muscles");
    }

    private void moveBackFin(){
        System.out.println("Fish move back fin");
    }

    @Override
    public void move(String speed){
        super.move(speed);
        moveMuscles();
        moveBackFin();
    }

    @Override
    public String toString() {
        return "Fish{" +
                "gills=" + gills +
                ", fins=" + fins +
                "} " + super.toString();
    }
}
