package dev.lpa;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> groceryList = new ArrayList<>();
        while (true) {
            System.out.println("""
                    Available Action :
                    0 - to shutdown
                    1 - to add items to the list (comma delimited list)
                    2 - to remove items from the list (comma delimited list)
                    """);
            System.out.println("Choose the options stated above : ");
            int choice = sc.nextInt();
            sc.nextLine();
            if(choice == 0){
                break;
            }
            else if(choice == 1){
                String list =  sc.nextLine();
                String[] groceryArray = list.split(",");
                AddToGroceryList(groceryList, groceryArray);
            } else if(choice == 2){
                String list =  sc.nextLine();
                String[] groceryArray = list.split(",");
                RemoveFromGroceryList(groceryList, groceryArray);
            }
        }
    }

    public static void AddToGroceryList(ArrayList<String> groceryList, String[] groceryArray){
        for(String item : groceryArray){
            if(!groceryList.contains(item.trim())){
                groceryList.add(item.trim());
            }
        }
        System.out.println("Grocery List is successfully added to the list.");
        System.out.println(groceryList);
    }
    public static void RemoveFromGroceryList(ArrayList<String> groceryList, String[] groceryArray){
        for(String item : groceryArray){
            groceryList.remove(item.trim());
        }
        System.out.println("Grocery List is successfully removed from the list.");
        System.out.println(groceryList);
    }


}
