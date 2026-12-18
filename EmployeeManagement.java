class Employee {
    int employeeId;
    String employeeName;
    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }
    protected double calculateSalary() {
        return 0;
    }
}
class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }
    protected double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}
class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}
class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }
    protected double calculateSalary() {
        return 12000;
    }
}
public class EmployeeManagement{
    public static void main(String[] args) {

        Employee emp;

        emp = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Permanent Salary: Rs." + emp.calculateSalary());

        System.out.println();

        emp = new ContractEmployee(102, "Rahul", 20, 800);
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Contract Salary: Rs." + emp.calculateSalary());

        System.out.println();

        emp = new Intern(103, "Priya");
        System.out.println("Employee ID: " + emp.employeeId);
        System.out.println("Employee Name: " + emp.employeeName);
        System.out.println("Intern Salary: Rs." + emp.calculateSalary());
    }
}
