
import java.util.Scanner;

abstract class Account {
    final int accountNumber;
    final double minimumBalance = 1000;
    double balance;

    Account(int no, double balance) {
        accountNumber = no;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    abstract void withdraw(double amount);
}

class SavingsAccount extends Account {
    SavingsAccount(int no, double balance) {
        super(no, balance);
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Required");
        }
    }
}

class CurrentAccount extends Account {
    CurrentAccount(int no, double balance) {
        super(no, balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Savings Account Number: ");
        int n1 = sc.nextInt();

        System.out.print("Enter Balance: ");
        double b1 = sc.nextDouble();

        SavingsAccount s = new SavingsAccount(n1, b1);

        System.out.print("Enter Deposit Amount: ");
        s.deposit(sc.nextDouble());

        System.out.print("Enter Withdrawal Amount: ");
        s.withdraw(sc.nextDouble());

        s.display();

        System.out.println();

        System.out.print("Enter Current Account Number: ");
        int n2 = sc.nextInt();

        System.out.print("Enter Balance: ");
        double b2 = sc.nextDouble();

        CurrentAccount c = new CurrentAccount(n2, b2);

        System.out.print("Enter Deposit Amount: ");
        c.deposit(sc.nextDouble());

        System.out.print("Enter Withdrawal Amount: ");
        c.withdraw(sc.nextDouble());

        c.display();

        sc.close();
    }
}
