
import java.util.Scanner;

abstract class Vehicle {
    final String regNo;
    double rate;

    Vehicle(String no, double rate) {
        regNo = no;
        this.rate = rate;
    }

    void display() {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Rental Rate: " + rate);
    }

    abstract double calculateRent(int days);
}

class Car extends Vehicle {
    Car(String no, double rate) {
        super(no, rate);
    }

    double calculateRent(int days) {
        return rate * days;
    }
}

class Bike extends Vehicle {
    Bike(String no, double rate) {
        super(no, rate);
    }

    double calculateRent(int days) {
        return rate * days + 100;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Registration Number: ");
        String r1 = sc.nextLine();

        System.out.print("Enter Car Rental Rate: ");
        double rate1 = sc.nextDouble();

        System.out.print("Enter Rental Days: ");
        int d1 = sc.nextInt();

        Vehicle v1 = new Car(r1, rate1);

        v1.display();
        System.out.println("Car Rent: " + v1.calculateRent(d1));

        sc.nextLine();

        System.out.println();

        System.out.print("Enter Bike Registration Number: ");
        String r2 = sc.nextLine();

        System.out.print("Enter Bike Rental Rate: ");
        double rate2 = sc.nextDouble();

        System.out.print("Enter Rental Days: ");
        int d2 = sc.nextInt();

        Vehicle v2 = new Bike(r2, rate2);

        v2.display();
        System.out.println("Bike Rent: " + v2.calculateRent(d2));

        sc.close();
    }
}
