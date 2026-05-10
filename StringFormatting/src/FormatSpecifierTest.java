import java.util.Date;

public class FormatSpecifierTest {
    public static void main(String[] args) {
        int num = 42;
        double dbl = 123.456789;
        String str = "Hello";
        char ch = 'A';
        boolean bool = true;
        Date date = new Date();

        System.out.printf("Integer (%%d): %d%n", num);
        System.out.printf("Floating (%%f): %f%n", dbl);
        System.out.printf("Scientific (%%e): %e%n", dbl);
        System.out.printf("General (%%g): %g%n", dbl);

        System.out.printf("String (%%s): %s%n", str);
        System.out.printf("Character (%%c): %c%n", ch);
        System.out.printf("Boolean (%%b): %b%n", bool);

        System.out.printf("Hex (%%x): %x%n", num);
        System.out.printf("Octal (%%o): %o%n", num);
        System.out.printf("Hashcode (%%h): %h%n", str);

        // Date & Time specifiers
        System.out.printf("Date (%%tD): %tD%n", date);
        System.out.printf("Time (%%tT): %tT%n", date);
        System.out.printf("12-hour time (%%tr): %tr%n", date);
        System.out.printf("Month name (%%tB): %tB%n", date);
        System.out.printf("Year (%%tY): %tY%n", date);

        System.out.printf("New Line (%%n) works like this.%n");

        // Width, precision, left justify examples
        System.out.printf("Width example (%%10d): %10d%n", num);
        System.out.printf("Precision example (%%.2f): %.2f%n", dbl);
        System.out.printf("Left justify (%%-10s): %-10sEND%n", str);
    }
}
