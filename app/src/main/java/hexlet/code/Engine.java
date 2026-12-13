package hexlet.code;

import hexlet.code.games.*;
import java.util.Scanner;

public class Engine {
    public static void play(String gameName, Scanner scanner) {
        System.out.println("Welcome to the Brain Games!");
        System.out.println("May I have your name?");
        String userName = scanner.next();
        System.out.println("Hello, " + userName + "!");
        int rounds = 0;

        while (rounds < 3) {
            String[] questionAndAnswer;

            switch (gameName) {
                case "even":
                    System.out.println(
                            "Answer 'yes' if the number is even, otherwise answer 'no'.");
                    questionAndAnswer = Even.getQuestionAndAnswer();
                    break;

                case "calc":
                    System.out.println("What is the result of the expression?");
                    questionAndAnswer = Calc.getQuestionAndAnswer();
                    break;

                case "gcd":
                    System.out.println("Find the greatest common divisor of given numbers.");
                    questionAndAnswer = Gcd.getQuestionAndAnswer();
                    break;

                case "progression":
                    System.out.println("What number is missing in the progression?");
                    questionAndAnswer = Progression.getQuestionAndAnswer();
                    break;

                case "prime":
                    System.out.println(
                            "Answer 'yes' if given number is prime. Otherwise answer 'no'.");
                    questionAndAnswer = Prime.getQuestionAndAnswer();
                    break;

                default:
                    return;
            }

            System.out.println("Question: " + questionAndAnswer[0]);
            System.out.print("Your answer: ");
            String userAnswer = scanner.next();

            String correctAnswer = questionAndAnswer[1];

            if (userAnswer.equals(correctAnswer)) {
                System.out.println("Correct!");
                rounds++;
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
