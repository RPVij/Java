package dev.lpa;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Main {
    public static void main(String[] args) {
        Consumer<String> printWords = new Consumer<String>() {
            @Override
            public void accept(String string) {
                String[] parts = string.split(" ");
                for(String word : parts) {
                    System.out.println(word);
                }
            }
        };

        Consumer<String> printWordsLambda= sentence -> {
            String[] parts = sentence.split(" ");
            for(String word : parts) {
                System.out.println(word);
            }
        };

        printWords.accept("Let's split this up into the array");
        printWordsLambda.accept("Let's split this up into the array");

        Consumer<String> printWordsForEach= sentence -> {
            String[] parts = sentence.split(" ");
            Arrays.asList(parts). forEach(word -> System.out.println(word));
        };

        printWordsForEach.accept("Let's split this up into the array");

        Consumer<String> printWordsConcise= sentence -> Arrays.asList(sentence.split(" ")).forEach(word -> System.out.println(word));
        ;

        printWordsConcise.accept("Let's split this up into the array");

        System.out.println("-----------------------------------------------");

        UnaryOperator<String> everySecondChar = source -> {
            StringBuilder returnVal = new StringBuilder();
            for(int i = 0; i < source.length(); i++){
                if(i%2==1){
                    returnVal.append(source.charAt(i));
                }
            }
            return returnVal.toString();
        };

        System.out.println(everySecondChar.apply("Hello"));
        System.out.println(everySecondCharacter(everySecondChar, "1234567890"));

        System.out.println("-----------------------------------------------");

        Supplier<String> iLoveJava = () -> "I Love Java!";
        Supplier<String> iLoveJava2 = () -> { return "I Love Java!";};

        System.out.println(iLoveJava.get());
        System.out.println(iLoveJava2.get());

    }

    public static String everySecondCharacter(Function<String, String> function, String source) {
        return function.apply(source);
    }

//    public static String everySecondChar(String source){
//        StringBuilder returnVal = new StringBuilder();
//        for(int i = 0; i < source.length(); i++){
//            if(i%2==1){
//                returnVal.append(source.charAt(i));
//            }
//        }
//        return returnVal.toString();
//    }
}
