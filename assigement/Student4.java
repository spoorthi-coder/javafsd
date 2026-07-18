import java.util.*;

class Student4 {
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

    static Student topper = null;

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student(101, "Rahul", 75));
        students.add(new Student(102, "Anjali", 58));
        students.add(new Student(103, "Kiran", 91));
        students.add(new Student(104, "Priya", 45));
        students.add(new Student(105, "Arun", 68));

        students.stream().forEach(student -> {

            if (topper == null || student.marks > topper.marks) {
                topper = student;
            }

        });

        System.out.println("Student with Highest Marks");
        System.out.println("ID : " + topper.id);
        System.out.println("Name : " + topper.name);
        System.out.println("Marks : " + topper.marks);
    }
}
