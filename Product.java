
class Product {
    int productId;
    String name;
    double price;

    static double tax;

    static {
        tax = 18.0;
        System.out.println("Inventory System Loaded");
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculatePrice(price));
    }

    static double calculatePrice(double price) {
        return price + (price * tax / 100);
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);

        System.out.println("Before Tax Change:");
        p1.display();
        p2.display();

        tax = 12.0;

        System.out.println("After Tax Change:");
        p1.display();
        p2.display();
    }
}
