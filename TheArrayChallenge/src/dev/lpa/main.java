package dev.lpa;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;

public class main {
    public static void main(String[] args) {
        int[] intArray = generateRandomArray(10);
        System.out.println(Arrays.toString(intArray));
        sortArrayDesc(intArray);
        System.out.println(Arrays.toString(intArray));

        Integer[] integerArray = generateRandomArrayIntegers(10);
        System.out.println(Arrays.toString(integerArray));
        sortArrayInBuilt(integerArray);
        System.out.println(Arrays.toString(integerArray));

    }

    public static int[] generateRandomArray(int size){
        int[] arr = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100);
        }
        return arr;
    }

    public static Integer[] generateRandomArrayIntegers(int size){
        Integer[] arr = new Integer[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100);
        }
        return arr;
    }

    public static void sortArrayDesc(int[] arr){
        int len = arr.length;
        for(int i=0; i<len-1; i++){
            for(int j=i+1; j<len; j++){
                if(arr[i]<arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    public static void sortArrayInBuilt(Integer[] arr){
        Arrays.sort(arr, Collections.reverseOrder());
    }
}
