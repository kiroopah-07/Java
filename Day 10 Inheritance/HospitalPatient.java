
import java.util.Scanner;

abstract class Patient {
    final int patientId;
    String name;

    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }

    abstract double treatmentCharge();
}

class Inpatient extends Patient {
    double charge;

    Inpatient(int id, String name, double charge) {
        super(id, name);
        this.charge = charge;
    }

    double treatmentCharge() {
        return charge + 2000;
    }
}

class Outpatient extends Patient {
    double charge;

    Outpatient(int id, String name, double charge) {
        super(id, name);
        this.charge = charge;
    }

    double treatmentCharge() {
        return charge + 500;
    }
}

public class HospitalPatient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Inpatient ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Treatment Charge: ");
        double c1 = sc.nextDouble();

        Patient p1 = new Inpatient(id1, name1, c1);

        System.out.print("Enter Outpatient ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter Treatment Charge: ");
        double c2 = sc.nextDouble();

        Patient p2 = new Outpatient(id2, name2, c2);

        System.out.println("\nInpatient Details");
        p1.display();
        System.out.println("Treatment Charge: " + p1.treatmentCharge());

        System.out.println("\nOutpatient Details");
        p2.display();
        System.out.println("Treatment Charge: " + p2.treatmentCharge());

        sc.close();
    }
}
