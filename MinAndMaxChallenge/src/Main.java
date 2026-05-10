import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double minValue = Double.MAX_VALUE;
        double maxValue = Double.MIN_VALUE;
        int counter = 1;
        while(true){
            try{
                System.out.print("Enter number #" + counter + ": ");
                Scanner input = new Scanner(System.in);
                String inputString = input.nextLine();
                double number = Double.parseDouble(inputString);
                minValue = Math.min(minValue, number);
                maxValue = Math.max(maxValue, number);
                counter++;
            }catch(NumberFormatException e){
                break;
            }
        }
        System.out.println("Total numbers input : " + (counter-1));
        System.out.println("Minimum value is " + minValue);
        System.out.println("Maximum value is " + maxValue);
    }
}
