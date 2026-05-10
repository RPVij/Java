public class Main extends Object{
    public static void main(String[] args) {
        Student max = new Student("Max", 20);
        System.out.println(max.toString());
        PrimarySchoolStudent jimmy = new PrimarySchoolStudent("Jimmy", 8, "carole");
        System.out.println(jimmy.toString());
    }
}

class Student{
    private String name;
    private int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

class PrimarySchoolStudent extends Student{
    private String parentName;

    PrimarySchoolStudent(String name, int age, String parentName){
        super(name, age);
        this.parentName = parentName;
    }

    @Override
    public String toString() {
        return "PrimarySchoolStudent{" +
                "parentName='" + parentName + '\'' +
                "} " + super.toString();
    }
}
