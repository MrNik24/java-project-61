package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Progression {
    public static void play() {
        String[][] rounds = new String[Engine.ROUNDS][2];

        for (var i = 0; i < Engine.ROUNDS; i++) {
            rounds[i] = getQuestionAndAnswer();
        }

        Engine.play("What number is missing in the progression?", rounds);
    }

    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int length = random.nextInt(6) + 5;
        int start = random.nextInt(21);
        int step = random.nextInt(10) + 1;
        int hiddenIndex = random.nextInt(length);

        String[] progression = generateProgression(length, start, step);

        String answer = progression[hiddenIndex];
        progression[hiddenIndex] = "..";

        String question = String.join(" ", progression);

        return new String[] {question, answer};
    }

    private static String[] generateProgression(int length, int start, int step) {
        String[] progression = new String[length];

        for (var i = 0; i < length; i++) {
            progression[i] = String.valueOf(start + i * step);
        }

        return progression;
    }
}
