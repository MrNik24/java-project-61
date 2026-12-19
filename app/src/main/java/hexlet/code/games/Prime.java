package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Prime {
    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (int i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play(
                "Answer 'yes' if given number is prime. Otherwise answer 'no'.", rounds, scanner);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int number = random.nextInt(100) + 1;

        String question = String.valueOf(number);
        String answer = isPrime(number) ? "yes" : "no";

        return new String[] {question, answer};
    }

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        if (number == 2) {
            return true;
        }

        if (number % 2 == 0) {
            return false;
        }

        for (var i = 3; i <= Math.sqrt(number); i += 2) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
