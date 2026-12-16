class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {
    int rollNumber;
    String department;
    Student(String name, int age, int rollNumber,String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}
class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;
    GraduateStudent(String name, int age, int rollNumber,String department, double cgpa,String thesisTitle) {

        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }
    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        }
        else if (cgpa >= 7) {
            return "First Class";
        }
        else {
            return "Pass";
        }
    }
    void display() {
        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
            "Arun", 23, 101, "Computer Science",
            9.2, "Artificial Intelligence"
        );

        GraduateStudent s2 = new GraduateStudent(
            "Priya", 24, 102, "Information Technology",
            7.5, "Cloud Computing"
        );

        GraduateStudent s3 = new GraduateStudent(
            "Rahul", 22, 103, "Electronics",
            6.2, "Embedded Systems"
        );

        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("\nStudent 2 Details:");
        s2.display();

        System.out.println("\nStudent 3 Details:");
        s3.display();
    }
}
