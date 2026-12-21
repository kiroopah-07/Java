
import java.util.Scanner;

abstract class Employee {
    final String policyCode;
    int presentDays;
    int absentDays;

    Employee(String code, int present, int absent) {
        policyCode = code;
        presentDays = present;
        absentDays = absent;
    }

    void attendanceReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
    }

    abstract double calculateDeduction();
}

class PermanentEmployee extends Employee {
    PermanentEmployee(String code, int p, int a) {
        super(code, p, a);
    }

    double calculateDeduction() {
        return absentDays * 500;
    }
}

class ContractEmployee extends Employee {
    ContractEmployee(String code, int p, int a) {
        super(code, p, a);
    }

    double calculateDeduction() {
        return absentDays * 300;
    }
}

public class EmployeeAttendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permanent Employee Policy Code: ");
        String code1 = sc.nextLine();

        System.out.print("Enter Present Days: ");
        int p1 = sc.nextInt();

        System.out.print("Enter Absent Days: ");
        int a1 = sc.nextInt();

        Employee e1 = new PermanentEmployee(code1, p1, a1);

        sc.nextLine();

        System.out.print("Enter Contract Employee Policy Code: ");
        String code2 = sc.nextLine();

        System.out.print("Enter Present Days: ");
        int p2 = sc.nextInt();

        System.out.print("Enter Absent Days: ");
        int a2 = sc.nextInt();

        Employee e2 = new ContractEmployee(code2, p2, a2);

        System.out.println("\nPermanent Employee Report");
        e1.attendanceReport();
        System.out.println("Salary Deduction: " + e1.calculateDeduction());

        System.out.println("\nContract Employee Report");
        e2.attendanceReport();
        System.out.println("Salary Deduction: " + e2.calculateDeduction());

        sc.close();
    }
}
