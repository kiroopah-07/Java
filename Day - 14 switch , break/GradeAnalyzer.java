import java.util.Scanner;

public class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade (A/B/C/D/F): ");
        char grade = sc.next().toUpperCase().charAt(0);

        switch (grade) {
            case 'A':
                System.out.println("Excellent Performance");
                System.out.println("Remarks: Outstanding");
                break;

            case 'B':
                System.out.println("Very Good Performance");
                System.out.println("Remarks: Keep it up");
                break;

            case 'C':
                System.out.println("Good Performance");
                System.out.println("Remarks: Improve more");
                break;

            case 'D':
                System.out.println("Average Performance");
                System.out.println("Remarks: Work harder");
                break;

            case 'F':
                System.out.println("Fail");
                System.out.println("Remarks: Need improvement");
                break;

            default:
                System.out.println("Invalid grade");
        }
    }
}