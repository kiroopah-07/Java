
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount)
            throws java.io.IOException {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {

        if (amount > 0 && balance - amount >= 5000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal rejected: Minimum balance required.");
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {

        if (amount > 0 && balance - amount >= -50000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal rejected: Overdraft limit exceeded.");
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {

        double actualAmount = amount - 2000;

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return balance;
        }

        if (actualAmount < 0) {
            actualAmount = 0;
        }

        if (balance >= actualAmount) {
            balance -= actualAmount;
            return balance;
        }

        System.out.println("Insufficient balance.");
        return balance;
    }
}

public class BankTest {
    public static void main(String[] args)
            throws java.io.IOException {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + b.withdraw(5000));

        b = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 20000);
        System.out.println("Senior Citizen Balance: " + b.withdraw(5000));
    }
}
