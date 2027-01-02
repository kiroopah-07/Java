import java.util.Scanner;

public class NumberAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                if (n > 0)
                    System.out.println("Positive");
                else if (n < 0)
                    System.out.println("Negative");
                else
                    System.out.println("Zero");
                break;

            case 2:
                if (n % 2 == 0)
                    System.out.println("Even");
                else
                    System.out.println("Odd");
                break;

            case 3:
                if (n % 5 == 0)
                    System.out.println("Divisible by 5");
                else
                    System.out.println("Not divisible by 5");
                break;

            case 4:
                int temp = Math.abs(n);
                int original = temp;
                int reverse = 0;

                while (temp > 0) {
                    reverse = reverse * 10 + temp % 10;
                    temp /= 10;
                }

                if (n >= 0 && original == reverse)
                    System.out.println("Palindrome");
                else
                    System.out.println("Not Palindrome");
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}