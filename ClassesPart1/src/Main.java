public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.setmake("Porsche");
        car.setmodel("Carrera");
        car.setDoors(2);
        car.setcolor("black");
        System.out.println("make = " + car.getMake());
        System.out.println("model = " + car.getModel());
        car.describeCar();

        Car targa = new Car();
        targa.setmake("Porsche");
        targa.setmodel("Targa");
        targa.setDoors(2);
        targa.setConvertible(false);
        targa.setcolor("black");
        car.describeCar();



    }
}
