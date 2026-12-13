package hexlet.code.games;

import java.util.Random;

public class Prime {
    public static String[] getQuestionAndAnswer() {
        Random random = new Random();

        int number = random.nextInt(100) + 1;

        var isPrime = true;

        if (number < 2) {
            isPrime = false;
        } else if (number == 2) {
            isPrime = true;
        } else if (number % 2 == 0) {
            isPrime = false;
        } else {
            for (int i = 3; i <= Math.sqrt(number); i += 2) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        String question = String.valueOf(number);
        String answer = isPrime ? "yes" : "no";

        return new String[] {question, answer};
    }
}
