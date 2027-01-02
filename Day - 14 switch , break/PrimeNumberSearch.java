import java.util.Scanner;

public class PrimeNumberSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting limit: ");
        int start = sc.nextInt();

        System.out.print("Enter ending limit: ");
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            if (i < 2)
                continue;

            boolean prime = true;

            for (int j = 2; j <= i / j; j++) {
                if (i % j == 0) {
                    prime = false;
                    break;
                }
            }

            if (!prime)
                continue;

            System.out.print(i + " ");
        }
    }
}