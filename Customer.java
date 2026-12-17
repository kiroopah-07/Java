
class Customer {
    String name;
    int products;
    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
        products = 0;
    }

    void addProducts(int n) {
        products += n;
        totalProducts += n;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Cart Products: " + products);
    }

    static void totalCartProducts() {
        System.out.println("Overall Products: " + totalProducts);
    }

    public static void main(String[] args) {
        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Ravi");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.totalCartProducts();
    }
}
