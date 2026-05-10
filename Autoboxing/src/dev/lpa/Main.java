package dev.lpa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Integer boxedInt = 15;
//        Integer deprecatedBoxing = new Integer(15);
        int unboxedInt = boxedInt;
        System.out.println(boxedInt);
        System.out.println(unboxedInt);
        System.out.println(boxedInt.getClass().getName());

        Double resultBox = getLiteralDoublePrimitive();
        double reultUnboxed = getDoubleObject();

        System.out.println(resultBox);
        System.out.println(reultUnboxed);

        Integer[] wrappedArray = new Integer[5];
        wrappedArray[0] = 50;
        System.out.println(Arrays.toString(wrappedArray));
        System.out.println(wrappedArray[0].getClass().getName());

        Character[] characterArray = {'a', 'b', 'c', 'd'};
        System.out.println(Arrays.toString(characterArray));

        var ourList = List.of(1, 2, 3, 4, 5, 6);
        System.out.println(ourList);
    }

    private static ArrayList<Integer> getList(int... varargs){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i : varargs){
            list.add(i);
        }
        return list;
    }

    private static int returnAnInt(Integer i){
        return i;
    }

    private static Integer returnAnInteger(int i){
        return i;
    }

    private static Double getDoubleObject(){
        return Double.valueOf(100.00);
    }

    private static double getLiteralDoublePrimitive(){
        return 100.00;
    }
}
