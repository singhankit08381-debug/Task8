import java.util.*;

class Question {
    String questionText;
    String[] options;
    int correctAnswer; // index of correct answer (0-based)

    // Constructor
    Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Display question and options
    void displayQuestion() {
        System.out.println("\n" + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    // Check answer
    boolean checkAnswer(int userAnswer) {
        return (userAnswer - 1) == correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> quiz = new ArrayList<>();

        // Add questions
        quiz.add(new Question("Which language is used for Android development?",
                new String[]{"Python", "Java", "C++", "Swift"}, 1));

        quiz.add(new Question("What does JVM stand for?",
                new String[]{"Java Virtual Machine", "Java Visual Model", "Just Virtual Mode", "Joint Video Module"}, 0));

        quiz.add(new Question("Which company developed Java?",
                new String[]{"Microsoft", "Sun Microsystems", "Google", "Apple"}, 1));

        quiz.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"this", "super", "extends", "implements"}, 2));

        quiz.add(new Question("Which of these is not a Java feature?",
                new String[]{"Object-Oriented", "Portable", "Dynamic", "Pointer Arithmetic"}, 3));

        int score = 0;

        // Run quiz
        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            q.displayQuestion();
            System.out.print("Your Answer (1-4): ");
            int answer = sc.nextInt();

            if (q.checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct Answer: " + (q.correctAnswer + 1) + ". " + q.options[q.correctAnswer]);
            }
        }

        // Final result
        System.out.println("\nQuiz Over!");
        System.out.println("Your Score: " + score + "/" + quiz.size());

        sc.close();
    }
}
