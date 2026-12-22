package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Gcd {
    public static void play() {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (var i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play("Find the greatest common divisor of given numbers.", rounds);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int firstNumber = random.nextInt(100) + 1;
        int secondNumber = random.nextInt(100) + 1;

        int gcd = calculateGcd(firstNumber, secondNumber);

        String question = firstNumber + " " + secondNumber;

        return new String[] {question, String.valueOf(gcd)};
    }

    private static int calculateGcd(int firstNumber, int secondNumber) {
        while (secondNumber != 0) {
            int remainder = firstNumber % secondNumber;
            firstNumber = secondNumber;
            secondNumber = remainder;
        }

        return firstNumber;
    }
}
