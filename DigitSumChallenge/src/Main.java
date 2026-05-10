public class Main {
    public static void main(String[] args) {
        System.out.println("SUM OF DIGITS "+sumDigits(12345));
        System.out.println("SUM OF DIGITS "+sumDigits(1234));
        System.out.println("SUM OF DIGITS "+sumDigits(-125));
        System.out.println("SUM OF DIGITS "+sumDigits(4));
        System.out.println("SUM OF DIGITS "+sumDigits(32123));
    }

    public static int sumDigits(int number){
        if(number<0) return -1;
        int sum = 0;
        while(number>0){
            sum +=  number%10;
            number/=10;
        }
        return sum;
    }
}
