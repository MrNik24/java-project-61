package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static final int ROUNDS = 3;
    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readUserInput() {
        return SCANNER.next();
    }

    public static void play(String rules, String[][] rounds) {
        System.out.println("Welcome to the Brain Games!");
        System.out.println("May I have your name?");
        String userName = readUserInput();
        System.out.println("Hello, " + userName + "!");

        System.out.println(rules);

        for (var i = 0; i < ROUNDS; i++) {
            String question = rounds[i][0];
            String correctAnswer = rounds[i][1];

            System.out.println("Question: " + question);
            System.out.print("Your answer: ");
            String userAnswer = readUserInput();

            if (userAnswer.equals(correctAnswer)) {
                System.out.println("Correct!");
            } else {
                System.out.println(
                        "'"
                                + userAnswer
                                + "' is the wrong answer ;(. "
                                + "The correct answer was '"
                                + correctAnswer
                                + "'.");
                System.out.println("Let's try again, " + userName + "!");
                return;
            }
        }

        System.out.println("Congratulations, " + userName + "!");
    }
}
