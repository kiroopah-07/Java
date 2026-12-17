
class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
    }

    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, 10000);
        BankAccount b2 = new BankAccount(102, 20000);

        System.out.println("Before Rate Change:");
        b1.display();
        b2.display();

        interestRate = 8.0;

        System.out.println("After Rate Change:");
        b1.display();
        b2.display();
    }
}
