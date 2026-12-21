abstract class Patient {
    final int patientId;
    String name;
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: " +calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {

    int numberOfDays;
    double dailyCharge;

    Inpatient(int id, String name, int numberOfDays,double dailyCharge) {

        super(id, name);
        this.numberOfDays = numberOfDays;
        this.dailyCharge = dailyCharge;
    }

    double calculateTreatmentCharge() {
        return numberOfDays * dailyCharge;
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double medicineCharge;

    Outpatient(int id, String name, double consultationFee, double medicineCharge) {

        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    double calculateTreatmentCharge() {
        return consultationFee + medicineCharge;
    }
}

public class Hospital{
    public static void main(String[] args) {
        Inpatient p1 = new Inpatient(
            101, "Arun", 5, 2000
        );
        Outpatient p2 = new Outpatient(
            102, "Rahul", 500, 1000
        );
        System.out.println("Inpatient Details");
        p1.displayDetails();
        System.out.println();
        System.out.println("Outpatient Details");
        p2.displayDetails();
    }
}
