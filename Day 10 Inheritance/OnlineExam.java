
import java.util.Scanner;

abstract class Question {
    String questionText;
    final int marks;

    Question(String text, int marks) {
        questionText = text;
        this.marks = marks;
    }

    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }

    abstract void evaluate(String answer);
}

class MCQ extends Question {
    MCQ(String text, int marks) {
        super(text, marks);
    }

    void evaluate(String answer) {
        if (answer.equalsIgnoreCase("A")) {
            System.out.println("Correct Answer");
        } else {
            System.out.println("Wrong Answer");
        }
    }
}

class Descriptive extends Question {
    Descriptive(String text, int marks) {
        super(text, marks);
    }

    void evaluate(String answer) {
        if (answer.length() >= 20) {
            System.out.println("Answer Submitted");
        } else {
            System.out.println("Answer is Too Short");
        }
    }
}

public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter MCQ Question: ");
        String q1 = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m1 = sc.nextInt();
        sc.nextLine();

        Question mcq = new MCQ(q1, m1);

        System.out.print("Enter MCQ Answer: ");
        String a1 = sc.nextLine();

        mcq.display();
        mcq.evaluate(a1);

        System.out.println();

        System.out.print("Enter Descriptive Question: ");
        String q2 = sc.nextLine();

        System.out.print("Enter Marks: ");
        int m2 = sc.nextInt();
        sc.nextLine();

        Question desc = new Descriptive(q2, m2);

        System.out.print("Enter Descriptive Answer: ");
        String a2 = sc.nextLine();

        desc.display();
        desc.evaluate(a2);

        sc.close();
    }
}
