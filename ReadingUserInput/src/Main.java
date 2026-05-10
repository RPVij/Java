import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int currentYear = 2025;

        try{
            System.out.println(getInputFromConsole(currentYear));
        } catch(NullPointerException e){
            System.out.println(getInputFromScanner(currentYear));
        }

    }

    public static String getInputFromConsole(int currentYear){
        String name = System.console().readLine("Hi, What's your name? ");
        System.out.println("Hi " + name + ", Thanks for taking the course!");

        String yearOfBirth = System.console().readLine("What year were you born? ");
        int age = currentYear - Integer.parseInt(yearOfBirth);
        return "So you are " + age + " years old.";
    }

    public static String getInputFromScanner(int currentYear){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hi, What's your name? ");
        String name = scanner.nextLine();
        System.out.println("Hi " + name + ", Thanks for taking the course!");
        int age = -1;
        boolean validDoy = false;
        System.out.println("What year were you born? ");
        do {
            System.out.println("Enter a year of birth >= " + (currentYear - 125) + " and <= " + (currentYear));
            String dateOfYear = scanner.nextLine();
            try{
                age = checkData(currentYear, dateOfYear);
                if(age==-1){
                    System.out.println("Sorry, you entered an invalid year!");
                }
                else{
                    validDoy = true;
                }
            } catch(NumberFormatException e){
                System.out.println("Characters are not allowed.");
            }
        }
        while(!validDoy);
        return "So you are " + age + " years old.";
    }

    public static int checkData(int currentYear, String dateOfYear){
        int doy = Integer.parseInt(dateOfYear);
        int minimumYear = currentYear - 125;

        if((doy<minimumYear)||(doy>currentYear)){
            return -1;
        }

        return currentYear-doy;
    }
}
