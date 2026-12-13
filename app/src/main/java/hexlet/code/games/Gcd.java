package hexlet.code.games;

import java.util.Random;

public class Gcd {
    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int firstNumber = random.nextInt(100) + 1;
        int secondNumber = random.nextInt(100) + 1;

        int a = firstNumber;
        int b = secondNumber;

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        int gcd = a;

        String question = firstNumber + " " + secondNumber;
        String answer = String.valueOf(gcd);

        return new String[] {question, answer};
    }
}
