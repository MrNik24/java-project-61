package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Even {
    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (var i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play("Answer 'yes' if the number is even, otherwise answer 'no'.", rounds, scanner);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int number = random.nextInt(100000);

        String correctAnswer = isEven(number) ? "yes" : "no";

        return new String[] {String.valueOf(number), correctAnswer};
    }

    private static boolean isEven(int number) {
        return number % 2 == 0;
    }
}
