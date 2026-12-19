package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Calc {
    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (var i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play("What is the result of the expression?", rounds, scanner);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int firstNumber = random.nextInt(100);
        int secondNumber = random.nextInt(100);
        int operation = random.nextInt(3);
        char operator;

        switch (operation) {
            case 0:
                operator = '+';
                break;

            case 1:
                operator = '-';
                break;

            default:
                operator = '*';
                break;
        }

        int correctAnswer = calculate(firstNumber, secondNumber, operator);

        String question = firstNumber + " " + operator + " " + secondNumber;

        return new String[] {question, String.valueOf(correctAnswer)};
    }

    private static int calculate(int firstNumber, int secondNumber, char operator) {
        switch (operator) {
            case '+':
                return firstNumber + secondNumber;
            case '-':
                return firstNumber - secondNumber;
            default:
                return firstNumber * secondNumber;
        }
    }
}
