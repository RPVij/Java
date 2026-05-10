public class precedence {
    public static void main(String[] args) {
        double d1 = 20.00;
        double d2 = 80.00;
        double d3 = (d1+d2)*100.00;
        double d4 = d3%40.00;

        System.out.println(d4);

        boolean b1 = d4==0.00;

        System.out.println(b1);

        if (!b1) {
            System.out.println("Got some remainder.");
        }

    }
}
