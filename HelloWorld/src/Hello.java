public class Hello {

    public static void main(String[] args) {
        System.out.println("Hello, Preetish");
        boolean isAlien = false;
        if (!isAlien) {
            System.out.println("It is not an alien");
            System.out.println("And I am scared of aliens !!!");
        }

        int topscore = 60;
        if (topscore == 100) {
            System.out.println("You got the high score !");
        }

        int secondTopScore = 81;
        if (topscore > secondTopScore && topscore < 100) {
            System.out.println("Greater then second top score and less than 100");
        }

        if (topscore > secondTopScore || topscore < 100) {
            System.out.println("Either both or one condition is true");
        }

        int newValue = 50;
        if(newValue == 50){
            System.out.println("This is an error !");
        }

        boolean isCar = false;
        if (!isCar){
            System.out.println("This is a car");
        }

        String makeOfCar = "Maruti";
        boolean isDomestic = makeOfCar == "Maruti" ? true : false;
        System.out.println("I am domestic and car is " + isDomestic);

        String s = (isDomestic) ? "This car is domestic" : "This car is not domestic";
        System.out.println(s);

        System.out.println(5);
        System.out.println("number " + 5);

        int willThisCompile = 2147483647 + 1;
        System.out.println(willThisCompile);
    }
}
