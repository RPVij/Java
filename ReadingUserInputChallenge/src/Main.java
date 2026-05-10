import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        double sum = 0;
        int counter = 1;
        System.out.println("--- START ---");
        while(counter<=5){
            try{
                System.out.print("Enter a number #" + counter + " : ");
                String number = scanner.nextLine();
                sum +=  Double.parseDouble(number);
                counter++;
            }
            catch(NumberFormatException e){
                System.out.println("Invalid input, characters and strings are not allowed");
                System.out.println("Enter a valid number");
            }
        }
        System.out.println("Sum of 5 input numbers is : " + sum);
        System.out.println("--- END ---");
    }
}
