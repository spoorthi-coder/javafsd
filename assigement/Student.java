import java.util.*;

class Student {

    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class Main {

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student(101, "Rahul", 75));
        students.add(new Student(102, "Anjali", 58));
        students.add(new Student(103, "Kiran", 91));
        students.add(new Student(104, "Priya", 45));
        students.add(new Student(105, "Arun", 68));

        System.out.println("Students with marks greater than 60:");

        for(Student s : students) {
            if(s.marks > 60) {
                System.out.println(s.id + " " + s.name + " " + s.marks);
            }
        }
    }
}