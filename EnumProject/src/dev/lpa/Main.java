package dev.lpa;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        DayOfTheWeek weekDay = DayOfTheWeek.TUE;
        System.out.println(weekDay);
        for(int i=0; i<10; i++){
            weekDay = getRandomDay();
            switchDayOfWeek(weekDay);
//            System.out.printf("Name is %s, Ordinal value = %d%n",
//                    weekDay.name(), weekDay.ordinal());
//            if(weekDay ==  DayOfTheWeek.TUE){
//                System.out.println("Found a Tuesday !!!");
//            }
        }

        for(Topping topping : Topping.values()){
            System.out.println(topping.name() + " : " + topping.getPrice());
        }
    }

    public static void switchDayOfWeek(DayOfTheWeek weekDay){
        int weekDayInteger = weekDay.ordinal()+1;
        switch(weekDay){
            case MON -> System.out.println(weekDayInteger + " Monday");
            case TUE -> System.out.println(weekDayInteger + " Tuesday");
            case WED -> System.out.println(weekDayInteger + " Wednesday");
            case THU -> System.out.println(weekDayInteger + " Thursday");
            case FRI -> System.out.println(weekDayInteger + " Friday");
            case SAT -> System.out.println(weekDayInteger + " Saturday");
            case SUN -> System.out.println(weekDayInteger + " Sunday");
            default -> System.out.println("Day not found");
        }
    }

    public static DayOfTheWeek getRandomDay(){
        int randomInteger = new Random().nextInt(7);
        var allDays = DayOfTheWeek.values();
        return allDays[randomInteger];
    }
}
