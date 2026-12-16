class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee,
           int patientsSeen) {

        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    double calculatePay() {
        return salary + (consultationFee * patientsSeen);
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Patients Seen: " + patientsSeen);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }
        return salary;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + (certifications * 1000);
    }

    void display() {
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
        System.out.println("Total Pay: " + calculatePay());
    }
}

public class HospitalStaff {
    public static void main(String[] args) {

        Staff[] staffList = new Staff[3];

        staffList[0] = new Doctor(
            101, "Arun", 50000,
            "Cardiologist", 500, 20
        );

        staffList[1] = new Nurse(
            102, "Priya", 30000,
            "Night", 5
        );

        staffList[2] = new Technician(
            103, "Kumar", 25000,
            "Blood Lab", 3
        );

        System.out.println("===== HOSPITAL PAYROLL REPORT =====");

        for (int i = 0; i < staffList.length; i++) {
            System.out.println("\n------------------------");
            staffList[i].display();
        }
    }
}
