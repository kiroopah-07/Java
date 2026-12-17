import java.util.ArrayList;

// Staff is abstract: a general "staff" has no pay rule of its own,
// so we never create "new Staff()". Each child defines calculatePay().
abstract class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();   // every child writes its own rule
    abstract String role();           // label used in the report
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee, int patientsSeen) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    // Pay = salary + (fee x patients seen)
    @Override
    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }

    @Override
    String role() { return "Doctor (" + specialization + ")"; }
}

class Nurse extends Staff {
    String shift;          // "Day" or "Night"
    int wardNumber;
    static final double NIGHT_ALLOWANCE = 3000;

    Nurse(int id, String name, double salary, String shift, int wardNumber) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    // Pay = salary, plus night allowance only if shift is Night
    @Override
    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + NIGHT_ALLOWANCE;
        }
        return salary;
    }

    @Override
    String role() { return "Nurse (Ward " + wardNumber + ", " + shift + ")"; }
}

class Technician extends Staff {
    String labName;
    int certifications;
    static final double BONUS_PER_CERT = 1500;

    Technician(int id, String name, double salary,
               String labName, int certifications) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    // Pay = salary + (bonus x number of certifications)
    @Override
    double calculatePay() {
        return salary + BONUS_PER_CERT * certifications;
    }

    @Override
    String role() { return "Technician (" + labName + ")"; }
}

public class Exe1 {
    public static void main(String[] args) {

        // One list holds all three kinds (parent type = Staff)
        ArrayList<Staff> staffList = new ArrayList<>();
        staffList.add(new Doctor(1, "Dr. Arun", 80000, "Cardiology", 500, 40));
        staffList.add(new Nurse(2, "Meena", 30000, "Night", 5));
        staffList.add(new Nurse(3, "Kavi", 30000, "Day", 2));
        staffList.add(new Technician(4, "Ravi", 25000, "Pathology", 3));

        System.out.println("========== PAYROLL REPORT ==========");
        System.out.printf("%-4s %-10s %-26s %10s%n", "ID", "Name", "Role", "Pay");

        double total = 0;
        for (Staff s : staffList) {
            // No instanceof needed: Java calls the correct calculatePay()
            double pay = s.calculatePay();
            System.out.printf("%-4d %-10s %-26s %10.2f%n",
                              s.id, s.name, s.role(), pay);
            total += pay;
        }

        System.out.println("------------------------------------");
        System.out.printf("Total payroll: %.2f%n", total);
    }
}