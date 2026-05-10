package dev.lpa;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> placeoVisit  = new LinkedList<>();
        placeoVisit.add("Sydney");
        placeoVisit.add(0, "Canberra");
//        System.out.println(placeoVisit);

        addMoreElements(placeoVisit);
//        System.out.println(placeoVisit);

//        removeElements(placeoVisit);

//        gettingElements(placeoVisit);
//        printItenerary(placeoVisit);
        testIterator(placeoVisit);
    }

    public static void addMoreElements(LinkedList<String> list){
        list.addFirst("Darwin");
        list.addLast("Hobart");
        // Queue Methods
        list.offer("Melbourne");
        list.offerFirst("Brisbane");
        list.offerLast("Toowoomba");
        // Stack Method
        list.push("Alice Springs");
        list.push("Melbourne");
    }

    public static void removeElements(LinkedList<String> list){
        list.remove(4);
        list.remove("Brisbane");

        System.out.println(list);
        String s1 = list.remove();
        System.out.println(s1 + " as removed");
        System.out.println(list);
        String s2 = list.removeFirst();
        System.out.println(s2 + " as removed");
        System.out.println(list);

        String s3 = list.removeLast();
        System.out.println(s3 + " as removed");
        System.out.println(list);

        String s4 = list.poll();
        System.out.println(s4 + " as removed");
        System.out.println(list);

        String s5 = list.pollFirst();
        System.out.println(s5 + " as removed");
        System.out.println(list);

        String s6 = list.pollLast();
        System.out.println(s6 + " as removed");
        System.out.println(list);
        String s7 = list.poll();
        System.out.println(s7 + " as removed");
        System.out.println(list);

        list.push("Sydney");
        System.out.println(list);
        list.pop();
        System.out.println(list);
    }

    private static void gettingElements(LinkedList<String> list){
        System.out.println("Retrieved Element "+list.get(4));
        System.out.println("First Element "+list.getFirst());
        System.out.println("Last Element "+list.getLast());
        System.out.println("Darwin is at position: " + list.indexOf("Darwin"));
        System.out.println("Melbourne is at position: " + list.lastIndexOf("Melbourne"));
        System.out.println("Element from element() " + list.element());
        System.out.println("Element from peek() " + list.peek());
        System.out.println("Element from peekFirst() " + list.peekFirst());
        System.out.println("Element from peekLast() " + list.peekLast());
        System.out.println(list);
    }

    public static void printItenerary(LinkedList<String> list){
        System.out.println("Trip starts at : " + list.getFirst());
        for(int i=1; i<list.size();i++){
            System.out.println("--> From: " + list.get(i-1) + ", to: " + list.get(i));
        }
        System.out.println("Trip ends at : " + list.getLast());

    }

    public static void printItenerary2(LinkedList<String> list){
        System.out.println("Trip starts at : " + list.getFirst());
        String previousTown = list.getFirst();
        for(String town: list){
            System.out.println("--> From: " + previousTown + ", to: " + town);
            previousTown = town;
        }
        System.out.println("Trip ends at : " + list.getLast());

    }

    public static void printItenerary3(LinkedList<String> list){
        System.out.println("Trip starts at : " + list.getFirst());
        var firstTown = list.getFirst();
        ListIterator<String> it = list.listIterator();
        while(it.hasNext()){
            var town = it.next();
            System.out.println("--> From: " + firstTown + ", to: " + town);

        }
        System.out.println("Trip ends at : " + list.getLast());

    }

    private static void testIterator(LinkedList<String> list){
        var it = list.listIterator();
        while (it.hasNext()){
//            System.out.println(it.next());
            if(it.next().equals("Brisbane")){
                it.add("Lake Wivenhoe");
            }
        }

        list.remove("Hobart");
        System.out.println("---------------------");
        System.out.println(list);
        var iterator = list.listIterator(3);
        System.out.println("---------------------");
        System.out.println(iterator.previous());
    }
}
