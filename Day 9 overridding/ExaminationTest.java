
class Examination {

    void calculateResult() {
        System.out.println("General Examination");
    }

    static void examType() {
        System.out.println("General Exam Type");
    }
}

class TheoryExamination extends Examination {

    @Override
    void calculateResult() {
        double written = 80;
        double internal = 20;

        double result = written * 0.80 + internal * 0.20;

        System.out.println("Theory Result: " + result);
    }

    static void examType() {
        System.out.println("Theory Exam");
    }
}

class PracticalExamination extends Examination {

    @Override
    void calculateResult() {
        double practical = 60;
        double viva = 40;

        double result = practical * 0.60 + viva * 0.40;

        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {

    @Override
    void calculateResult() {
        double project = 70;
        double presentation = 30;

        double result = project * 0.70 + presentation * 0.30;

        System.out.println("Project Result: " + result);
    }
}

public class ExaminationTest {
    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination e : exams) {
            e.calculateResult();
        }

        System.out.println("\nStatic Method Hiding:");

        Examination e = new TheoryExamination();

        e.examType();
        TheoryExamination.examType();
    }
}
