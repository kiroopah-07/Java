
abstract class Employee {
    final int empId;
    String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
    }

    abstract double calculateSalary();
}

class TeachingStaff extends Employee {
    TeachingStaff(int id, String name) {
        super(id, name);
    }

    double calculateSalary() {
        return 50000;
    }
}

class AdministrativeStaff extends Employee {
    AdministrativeStaff(int id, String name) {
        super(id, name);
    }

    double calculateSalary() {
        return 30000;
    }
}

public class UniversityEmployee {
    public static void main(String[] args) {
        Employee e1 = new TeachingStaff(101, "Arun");
        Employee e2 = new AdministrativeStaff(102, "Kumar");

        e1.display();
        System.out.println("Salary: " + e1.calculateSalary());

        System.out.println();

        e2.display();
        System.out.println("Salary: " + e2.calculateSalary());
    }
}
