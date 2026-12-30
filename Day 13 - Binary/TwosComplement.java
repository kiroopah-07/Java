
import java.util.Scanner;

public class TwosComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.nextLine();

        String ones = "";

        for (int i = 0; i < binary.length(); i++) {
            ones += (binary.charAt(i) == '0') ? '1' : '0';
        }

        String twos = "";
        int carry = 1;

        for (int i = ones.length() - 1; i >= 0; i--) {
            int sum = (ones.charAt(i) - '0') + carry;

            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);

        int original = Integer.parseInt(binary, 2);
        int complement = Integer.parseInt(twos, 2);

        int result = (original + complement) %
                     (int)Math.pow(2, binary.length());

        System.out.println("Verification Result: " + result);

        if (result == 0)
            System.out.println("Verified Successfully");
        else
            System.out.println("Verification Failed");

        sc.close();
    }
}
