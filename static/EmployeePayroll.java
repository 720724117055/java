class Employee {

    static int nextId = 1001;
    static int totalEmployees = 0;

    int employeeId;
    String name;
    double salary;

    Employee(String name, double salary) {

        employeeId = nextId;
        nextId++;

        this.name = name;
        this.salary = salary;

        totalEmployees++;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    static void getTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class EmployeePayroll{
    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Charan", 35000);
        Employee e4 = new Employee("Divya", 40000);
        Employee e5 = new Employee("Ezhil", 45000);

        System.out.println("EMPLOYEE DETAILS");
        System.out.println("======================");
        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();
        Employee.getTotalEmployees();
    }
}
