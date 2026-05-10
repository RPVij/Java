package dev.lpa;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] myIntArray = new int[10];
        myIntArray[5] = 50;

        double[] myDoubleArray = new double[10];
        myDoubleArray[2] = 3;
        System.out.println(myDoubleArray[2]);

        int[] firstFivePositives = new int[]{1, 2, 3, 4, 5};
        System.out.println(firstFivePositives);

        int[] anonymous = {1, 2, 3, 4, 5};
        System.out.println(anonymous.length);
        System.out.println(Arrays.toString(anonymous));
        System.out.println("first = " + anonymous[0]);
        System.out.println("last = " + anonymous[anonymous.length-1]);

        int []newArray;
//        a = new int[] {1, 2, 3, 4, 5};
        newArray = new int[5];

        for(int i=0; i<newArray.length; i++){
            newArray[i] = newArray.length-i;
        }

        for (int j : newArray) {
            System.out.println(j);
        }

        System.out.println("newArray = " + newArray);
        System.out.println("newArray = " + Arrays.toString(newArray));

        Object objectVariable = newArray;
        if(objectVariable instanceof int[]){
            System.out.println("objectVariable is int[]");
        }

        Object[] objectArray = new Object[5];
        objectArray[0] = "hello";
        objectArray[1] = new StringBuffer("world");
        objectArray[2] = 3;
        objectArray[3] = 4.5;
        objectArray[4] = newArray;

        System.out.println("objectArray = " + Arrays.toString(objectArray));
    }
}
