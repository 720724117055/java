class Examination {
    public void calculateResult() {
        System.out.println("General Examination Result");
    }
    public static void examType() {
        System.out.println("General Examination");
    }

    public void calculateResult(int marks) {
        System.out.println("Total Marks: " + marks);
    }
}
class TheoryExamination extends Examination {

    double written;
    double internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    public void calculateResult() {
        double result = (written * 0.80) + (internal * 0.20);

        System.out.println("Theory Examination Result: " + result);
    }

    public static void examType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {

    double practical;
    double viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }
    public void calculateResult() {
        double result = (practical * 0.60) + (viva * 0.40);

        System.out.println("Practical Examination Result: " + result);
    }
}

class ProjectExamination extends Examination {

    double project;
    double presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    public void calculateResult() {
        double result = (project * 0.70) + (presentation * 0.30);

        System.out.println("Project Examination Result: " + result);
    }
}
public class University{

    public static void main(String[] args) {
        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination(80, 90);
        exams[1] = new PracticalExamination(85, 95);
        exams[2] = new ProjectExamination(90, 80);

        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }

        System.out.println("\nStatic Method Demonstration");

        Examination e = new TheoryExamination(80, 90);

        e.examType();

        TheoryExamination.examType();

        System.out.println("\nCompile-time Method Selection");

        e.calculateResult(75);
    }
}
