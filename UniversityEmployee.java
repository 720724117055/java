abstract class Employee {
    final int employeeId;
    final String name;
    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }
    abstract double calculateSalary();
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}
class TeachingStaff extends Employee {
    double basicSalary;
    TeachingStaff(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary;
    AdministrativeStaff(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}
public class UniversityEmployee{
    public static void main(String[] args) {
        TeachingStaff t1 = new TeachingStaff(101, "Arun", 30000);

        AdministrativeStaff a1 = new AdministrativeStaff(102, "Rahul", 25000);
        System.out.println("Teaching Staff Details");
        t1.displayDetails();

        System.out.println();

        System.out.println("Administrative Staff Details");
        a1.displayDetails();
    }
}
