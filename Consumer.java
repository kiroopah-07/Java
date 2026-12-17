
class Consumer {
    int consumerNumber;
    double units;
    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: " + calculateBill(units));
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Before Rate Change:");
        c1.display();
        c2.display();

        pricePerUnit = 6.50;

        System.out.println("After Rate Change:");
        c1.display();
        c2.display();
    }
}
