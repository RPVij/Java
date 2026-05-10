public class Main {
    public static void main(String[] args) {
        System.out.println(toCms(68));
        System.out.println(toCms(5, 8));
    }

    public static double toCms(int inches){
        return inches*2.54;
    }

    public static double toCms(int feet, int inches){
        int totalInches = feet*12 + inches;
        return toCms(totalInches);
    }
}
