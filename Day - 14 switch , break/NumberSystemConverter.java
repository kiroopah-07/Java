import java.util.Scanner;

public class NumberSystemConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        String result = "";
        int num = n;

        switch (choice) {
            case 1:
                do {
                    result = (num % 2) + result;
                    num /= 2;
                } while (num > 0);
                System.out.println("Binary: " + result);
                break;

            case 2:
                do {
                    result = (num % 8) + result;
                    num /= 8;
                } while (num > 0);
                System.out.println("Octal: " + result);
                break;

            case 3:
                char[] hex = "0123456789ABCDEF".toCharArray();
                do {
                    result = hex[num % 16] + result;
                    num /= 16;
                } while (num > 0);
                System.out.println("Hexadecimal: " + result);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}