
class Employee {
    int empId;
    String empName;

    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    protected double calculateSalary() {
        return 0.0;
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    @Override
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20)
                + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class EmployeeTest {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Employee Salary: "
                + e.calculateSalary());

        e = new ContractEmployee(102, "Kumar", 20, 800);
        System.out.println("Contract Employee Salary: "
                + e.calculateSalary());

        e = new Intern(103, "Ravi");
        System.out.println("Intern Salary: "
                + e.calculateSalary());
    }
}
