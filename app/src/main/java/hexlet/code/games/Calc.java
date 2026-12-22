package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Calc {
    public static void play() {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (var i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play("What is the result of the expression?", rounds);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int firstNumber = random.nextInt(100);
        int secondNumber = random.nextInt(100);

        char[] operators = {'+', '-', '*'};
        char operator = operators[random.nextInt(operators.length)];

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
            case '*':
                return firstNumber * secondNumber;
            default:
                throw new RuntimeException("Unknown operator " + operator);
        }
    }
}
