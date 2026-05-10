public class Main {
    public static void main(String[] args) {
        printInformation("Hello World");
        printInformation("    ");

        String helloWorld = "Hello World";
        System.out.printf("Index of r = %d %n", helloWorld.indexOf('r'));
        System.out.printf("Index of r = %d %n", helloWorld.indexOf("World"));
        System.out.printf("Index of r = %d %n", helloWorld.indexOf('l'));
        System.out.printf("Index of r = %d %n", helloWorld.lastIndexOf('l'));

        System.out.printf("Index of r = %d %n", helloWorld.indexOf('l', 3));
        System.out.printf("Index of r = %d %n", helloWorld.lastIndexOf('l', 8));

        String helloWorldLower = helloWorld.toLowerCase();
        if(helloWorldLower.equals(helloWorld)){
            System.out.println("Value Matches Exactly");
        }

        if(helloWorldLower.equalsIgnoreCase(helloWorld)){
            System.out.println("Value Matches Exactly ignoring case");
        }

        if(helloWorld.startsWith("Hello")){
            System.out.println("String starts with Hello");
        }

        if(helloWorld.endsWith("World")){
            System.out.println("String ends with World");
        }

        if(helloWorld.contains("World")){
            System.out.println("String contains World");
        }

        if(helloWorld.contentEquals("Hello World")){
            System.out.println("String contents equals Hello World");
        }
    }

    public static void printInformation(String string){
        int length = string.length();
        System.out.printf("Length = %d %n", length);
        if(string.isEmpty()){
            System.out.printf("Empty String%n");
            return;
        }
        if(string.isBlank()){
            System.out.printf("Blank String%n");
            return;
        }
        System.out.printf("First char = %c %n", string.charAt(0));
        System.out.printf("Last char = %c %n", string.charAt(length-1));
    }
}
