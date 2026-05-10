package dev.lpa;

import dev.lpa.model.LPAStudent;
import dev.lpa.model.LPAStudentComparator;
import dev.lpa.model.Student;
import dev.lpa.util.QueryItem;
import dev.lpa.util.QueryList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Employee(String name) implements QueryItem{
    @Override
    public boolean matchFieldValue(String fieldName, String value) {
        return false;
    }
}

public class Main {
    public static void main(String[] args) {
//        int studentCount = 10;
//        List<Student> students = new ArrayList<>();
//        for(int i = 0; i < studentCount; i++){
//            students.add(new Student());
//        }
//        students.add(new LPAStudent());
////        printMoreList(students);
//        List<LPAStudent> lpastudents = new ArrayList<>();
//        for(int i = 0; i < studentCount; i++){
//            lpastudents.add(new LPAStudent());
//        }
////        printMoreList(lpastudents);
//        var queryList = new QueryList<>(lpastudents);
//        var matches = queryList.getMatches(
//                "course", "Python"
//        );
//
////        printMoreList(matches);
//
//        var student2021 = QueryList.<Student>getMatches(new ArrayList<>(), "YearStarted", "2021");
//        printMoreList(student2021);
//
////        QueryList<Employee> employeeList = new QueryList<>();

        QueryList<LPAStudent> queryList = new QueryList<>();
        for(int i=0; i<25; i++){
            queryList.add(new LPAStudent());
        }

        System.out.println("Ordered");
        queryList.sort(Comparator.naturalOrder());

        printList(queryList);

        System.out.println("Matches");
        var matches = queryList.getMatches("PercentComplete", "50").getMatches("Course", "Python");
        matches.sort(new LPAStudentComparator());
        printList(matches);

        System.out.println("Ordered");
        matches.sort(null);
        printList(matches);

    }

    public static void printList(List<?> students){
        for(var student : students){
            System.out.println(student);
        }
    }

//    public static void printMoreList(List<? extends Student> students){
//        for(var student : students){
//            System.out.println(student.getYearStarted() + " : " + student);
//        }
//        System.out.println();
//    }

//    public static <T extends Student> void printList(List<T> students){
//        for(var student : students){
//            System.out.println(student);
//        }
//        System.out.println();
//    }
}
