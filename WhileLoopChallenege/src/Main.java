public class Main {
    public static void main(String[] args) {
        int number=4;
        int finishNumber=20;
        int oddNumbers = 0;
        int evenNumbers = 0;
        while(number<=finishNumber){
            number++;
            if(!isEven(number)){
                oddNumbers++;
                continue;
            }
            evenNumbers++;
            System.out.println("Even number "+number);
            if(evenNumbers == 5) break;
        }
        System.out.println("Odd numbers "+oddNumbers);
        System.out.println("Odd numbers "+evenNumbers);
    }

    public static boolean isEven(int number){
        return number % 2 == 0;
    }
}
