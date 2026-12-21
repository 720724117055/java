abstract class Question {
    String questionText;
    final int maximumMarks;
    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    abstract int evaluateAnswer(String answer);

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }
}
class MCQQuestion extends Question {
    String correctAnswer;
    MCQQuestion(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }
    int evaluateAnswer(String answer) {

        if (answer.equalsIgnoreCase(correctAnswer)) {
            return maximumMarks;
        } else {
            return 0;
        }
    }
}
class DescriptiveQuestion extends Question {
    String expectedKeyword;
    DescriptiveQuestion(String questionText, int marks, String expectedKeyword) {
        super(questionText, marks);
        this.expectedKeyword = expectedKeyword;
    }
    int evaluateAnswer(String answer) {

        if (answer.toLowerCase().contains(expectedKeyword.toLowerCase())) {
            return maximumMarks;
        } else {
            return 0;
        }
    }
}
public class OnlineExamination{

    public static void main(String[] args) {

        MCQQuestion q1 = new MCQQuestion(
            "Which language is used for Android development?",
            5,
            "Java"
        );

        DescriptiveQuestion q2 = new DescriptiveQuestion(
            "Explain Object Oriented Programming.",
            10,
            "objects"
        );

        System.out.println("Multiple Choice Question");
        q1.displayQuestion();

        String answer1 = "Java";
        System.out.println("Student Answer: " + answer1);
        System.out.println("Marks Obtained: " + q1.evaluateAnswer(answer1));

        System.out.println();

        System.out.println("Descriptive Question");
        q2.displayQuestion();

        String answer2 = "OOP is based on objects and classes.";
        System.out.println("Student Answer: " + answer2);
        System.out.println("Marks Obtained: " +q2.evaluateAnswer(answer2));
    }
}
