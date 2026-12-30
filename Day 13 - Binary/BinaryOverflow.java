
import java.util.Scanner;

public class BinaryOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bit size: ");
        int n = sc.nextInt();

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int x = Integer.parseInt(a, 2);
        int y = Integer.parseInt(b, 2);

        int sum = x + y;
        int max = (1 << n) - 1;

        String result = Integer.toBinaryString(sum & max);

        while (result.length() < n) {
            result = "0" + result;
        }

        System.out.println("Binary Sum: " + result);

        if (sum > max)
            System.out.println("Overflow Occurred");
        else
            System.out.println("No Overflow");

        sc.close();
    }
}
