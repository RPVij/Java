package dev.lpa.domain;

import java.util.Comparator;

public class Employee {

    public static class EmployeeComparator <T extends Employee> implements Comparator<Employee> {
        private String parameter;

        public EmployeeComparator() {
            this.parameter = "name";
        }

        public EmployeeComparator(String parameter) {
            this.parameter = parameter;
        }

        @Override
        public int compare(Employee o1, Employee o2) {
            return switch(parameter){
                case "employeeId" -> o1.employeeId - o2.employeeId;
                case "name" -> o1.name.compareTo(o2.name);
                case "yearStarted" -> o1.yearStarted -  o2.yearStarted;
                default -> o1.getName().compareTo(o2.getName());
            };
        }
    }

    private int employeeId;
    private String name;
    private int yearStarted;

    public Employee() {
    }

    public Employee(int employeeId, String name, int yearStarted) {
        this.employeeId = employeeId;
        this.name = name;
        this.yearStarted = yearStarted;
    }

    public String getName(){
        return name;
    }

    public String toString(){
        return employeeId + " " + name + " " + yearStarted;
    }
}
