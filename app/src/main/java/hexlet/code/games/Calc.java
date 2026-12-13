package hexlet.code.games;

import java.util.Random;

public class Calc {
    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int firstNumber = random.nextInt(100);
        int secondNumber = random.nextInt(100);
        int operation = random.nextInt(3);
        char operator;
        int correctAnswer;

        switch (operation) {
            case 0:
                operator = '+';
                correctAnswer = firstNumber + secondNumber;
                break;

            case 1:
                operator = '-';
                correctAnswer = firstNumber - secondNumber;
                break;

            default:
                operator = '*';
                correctAnswer = firstNumber * secondNumber;
                break;
        }

        String question = firstNumber + " " + operator + " " + secondNumber;

        return new String[] {question, String.valueOf(correctAnswer)};
    }
}
