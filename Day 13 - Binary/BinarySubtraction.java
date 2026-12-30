
import java.util.Scanner;

public class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        int n = Math.max(a.length(), b.length());

        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');

        String complement = "";

        for (int i = 0; i < n; i++) {
            complement += (b.charAt(i) == '0') ? '1' : '0';
        }

        String result = "";
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (complement.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }

        String finalResult = "";
        carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') +
                      (result.charAt(i) - '0') + carry;

            finalResult = (sum % 2) + finalResult;
            carry = sum / 2;
        }

        System.out.println("Subtraction Result: " + finalResult);
        sc.close();
    }
}
