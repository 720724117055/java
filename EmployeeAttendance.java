abstract class Employee {
    int employeeId;
    String name;
    final String policyCode;

    int totalDays;
    int presentDays;
    double salary;

    Employee(int employeeId, String name, String policyCode,
             int totalDays, int presentDays, double salary) {

        this.employeeId = employeeId;
        this.name = name;
        this.policyCode = policyCode;
        this.totalDays = totalDays;
        this.presentDays = presentDays;
        this.salary = salary;
    }

    abstract void calculateDeduction();
    void recordAttendance() {
        System.out.println("Employee Name: " + name);
        System.out.println("Total Working Days: " + totalDays);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + (totalDays - presentDays));
    }

    void generateReport() {
        System.out.println("\n----- Attendance Report -----");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        recordAttendance();
        calculateDeduction();
    }
}
class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, String policy,
                      int total, int present, double salary) {
        super(id, name, policy, total, present, salary);
    }

    void calculateDeduction() {
        int absentDays = totalDays - presentDays;
        double dailySalary = salary / totalDays;
        double deduction = dailySalary * absentDays;

        System.out.println("Employee Type: Permanent");
        System.out.println("Salary: " + salary);
        System.out.println("Salary Deduction: " + deduction);
        System.out.println("Final Salary: " + (salary - deduction));
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(int id, String name, String policy,
                     int total, int present, double salary) {
        super(id, name, policy, total, present, salary);
    }
    void calculateDeduction() {
        int absentDays = totalDays - presentDays;
        double dailySalary = salary / totalDays;
        double deduction = dailySalary * absentDays * 1.5;

        System.out.println("Employee Type: Contract");
        System.out.println("Salary: " + salary);
        System.out.println("Salary Deduction: " + deduction);
        System.out.println("Final Salary: " + (salary - deduction));
    }
}

public class EmployeeAttendance{
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
            101, "Anees", "POL101", 30, 25, 30000
        );

        Employee e2 = new ContractEmployee(
            102, "Rahul", "POL102", 30, 25, 20000
        );

        e1.generateReport();
        e2.generateReport();
    }
}
