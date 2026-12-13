package hexlet.code.games;

import java.util.Random;

public class Progression {
    public static String[] getQuestionAndAnswer() {
        Random random = new Random();

        int length = random.nextInt(6) + 5;
        int start = random.nextInt(21);
        int step = random.nextInt(10) + 1;
        int hiddenIndex = random.nextInt(length);

        StringBuilder question = new StringBuilder();
        String answer = "";

        for (int i = 0; i < length; i++) {
            int currentElement = start + i * step;

            if (i == hiddenIndex) {
                question.append("..");
                answer = String.valueOf(currentElement);
            } else {
                question.append(currentElement);
            }

            if (i < length - 1) {
                question.append(" ");
            }
        }

        return new String[] {question.toString(), answer};
    }
}
