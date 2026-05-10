public class Main {
    public static void main(String[] args) {
        int counter = 0;
        for(int i=0; i<=1000; i++){
            if(isPrime(i)){
                System.out.println(i);
                counter++;
            }
            if(counter ==3)break;
        }
        System.out.println("The count of number of Prime Number is " + counter);
    }

    public static boolean isPrime(int wholeNumber){
        if (wholeNumber <= 2){
            return wholeNumber == 2;
        }
        for(int divisor=2; divisor*divisor<wholeNumber; divisor++){
            if (wholeNumber % divisor == 0){
                return false;
            }
        }
        return true;
    }
}
