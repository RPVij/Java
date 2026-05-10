package dev.lpa;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//        int[][] array2d = new int[4][4];
//        System.out.println(Arrays.toString(array2d));
//        System.out.println("array2d.length = " + array2d.length);
//
//        System.out.println("#".repeat(50));
//
//        for(int[] outer : array2d){
//            System.out.println(Arrays.toString(outer));
//        }
//
//        System.out.println("#".repeat(50));
//
//        for(int i=0; i<array2d.length; i++){
//            var innerArray = array2d[i];
//            for(int j=0; j<array2d.length; j++){
//                array2d[j][i] = (i*10) + (j+1);
//            }
//        }
//
//        System.out.println("#".repeat(50));
//
//        for(var outer : array2d){
//            for(var inner : outer){
//                System.out.print(inner + " ");
//            }
//            System.out.println();
//        }
//
//        System.out.println("#".repeat(50));
//
//        System.out.println(Arrays.deepToString(array2d));
//
//        array2d[1] = new int[] {10, 20, 30};
//        System.out.println(Arrays.deepToString(array2d));

        Object[] anyArray = new Object[3];
        System.out.println(Arrays.toString(anyArray));
        anyArray[0] = new String[] {"a", "b", "c"};
        System.out.println(Arrays.deepToString(anyArray));

        anyArray[1] = new String[][]{
                {"1", "2"},
                {"3", "4", "5"},
                {"6", "7", "8", "9"}
        };
        System.out.println(Arrays.deepToString(anyArray));

        anyArray[2] = new int[2][2][2];
        System.out.println(Arrays.deepToString(anyArray));

        for(var element : anyArray){
            System.out.println("Element Type = " + element.getClass().getSimpleName());
            System.out.println("Element = " + element);
            System.out.println(Arrays.deepToString((Object [])element));
        }
    }
}
