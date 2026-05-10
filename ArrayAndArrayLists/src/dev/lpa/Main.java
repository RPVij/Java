package dev.lpa;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        String[] originalArray = new String[]{"First", "Second", "Third"};
        String[] anotherArray = new String[]{"First", "Second", "Third", "Fourth"};

        System.out.println(Arrays.toString(originalArray));
        System.out.println(Arrays.toString(anotherArray));

        var originalList = Arrays.asList(originalArray);

        originalList.set(0, "one");

        System.out.println("list: " + originalList);
        System.out.println("array: " + Arrays.toString(originalArray));

        originalList.sort(Comparator.naturalOrder());
        System.out.println("sorted: " + Arrays.toString(originalArray));


        List<String> newList = Arrays.asList("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday",  "Friday", "Saturday");
        System.out.println("newList: " + newList);

    }
}
