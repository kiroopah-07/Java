
import java.util.Scanner;

abstract class Payment {
    final int transactionId;
    double amount;

    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    void validate() {
        System.out.println("Transaction ID: " + transactionId);

        if (amount > 0) {
            System.out.println("Transaction Validated");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {
    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class UPI extends Payment {
    UPI(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("UPI Payment: " + amount);
    }
}

class NetBanking extends Payment {
    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Net Banking Payment: " + amount);
    }
}

public class PaymentGateway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Card Transaction ID: ");
        int id1 = sc.nextInt();

        System.out.print("Enter Amount: ");
        double a1 = sc.nextDouble();

        Payment p1 = new CreditCard(id1, a1);

        p1.validate();
        if (a1 > 0)
            p1.processPayment();

        System.out.println();

        System.out.print("Enter UPI Transaction ID: ");
        int id2 = sc.nextInt();

        System.out.print("Enter Amount: ");
        double a2 = sc.nextDouble();

        Payment p2 = new UPI(id2, a2);

        p2.validate();
        if (a2 > 0)
            p2.processPayment();

        System.out.println();

        System.out.print("Enter Net Banking Transaction ID: ");
        int id3 = sc.nextInt();

        System.out.print("Enter Amount: ");
        double a3 = sc.nextDouble();

        Payment p3 = new NetBanking(id3, a3);

        p3.validate();
        if (a3 > 0)
            p3.processPayment();

        sc.close();
    }
}
