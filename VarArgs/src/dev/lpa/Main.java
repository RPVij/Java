package dev.lpa;

import java.util.Arrays;

public class Main {
    public static void main(String... args) {
        System.out.println("Hello World");
        String[] splitStrings = "Hello World Again".split(" ");
        printText(splitStrings);
        System.out.println("_".repeat(50));
        printText("Hello", "World", "Again");

        System.out.println("_".repeat(50));
        printText();

        String[] Array = {"first","second","third","fourth","fifth"};
        System.out.println(String.join(",",Array));
        System.out.println(Arrays.toString(Array));
    }

    private static void printText(String... textList){
        for(String text: textList){
            System.out.println(text);
        }
    }
}
