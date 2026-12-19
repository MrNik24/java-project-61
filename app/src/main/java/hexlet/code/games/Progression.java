package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;
import java.util.Scanner;

public class Progression {
    public static void play(Scanner scanner) {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (var i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play("What number is missing in the progression?", rounds, scanner);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int length = random.nextInt(6) + 5;
        int start = random.nextInt(21);
        int step = random.nextInt(10) + 1;
        int hiddenIndex = random.nextInt(length);

        int[] progression = generateProgression(length, start, step);

        StringBuilder question = new StringBuilder();
        String answer = "";

        for (int i = 0; i < length; i++) {
            if (i == hiddenIndex) {
                question.append("..");
                answer = String.valueOf(progression[i]);
            } else {
                question.append(progression[i]);
            }

            if (i < length - 1) {
                question.append(" ");
            }
        }

        return new String[] {question.toString(), answer};
    }

    private static int[] generateProgression(int length, int start, int step) {
        int[] progression = new int[length];

        for (var i = 0; i < length; i++) {
            progression[i] = start + i * step;
        }

        return progression;
    }
}
