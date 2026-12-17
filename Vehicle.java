
class Vehicle {
    String regNumber;
    String type;
    static int count = 0;

    Vehicle(String regNumber, String type) {
        this.regNumber = regNumber;
        this.type = type;
        count++;
    }

    void display() {
        System.out.println("Registration Number: " + regNumber);
        System.out.println("Vehicle Type: " + type);
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }

    static void compareCategory(Vehicle v1, Vehicle v2) {
        if (v1.type.equals(v2.type))
            System.out.println("Same Category");
        else
            System.out.println("Different Category");
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN60AB1234", "Car");
        Vehicle v2 = new Vehicle("TN60CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN60EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.totalVehicles();
        Vehicle.compareCategory(v1, v2);
        Vehicle.compareCategory(v1, v3);
    }
}
