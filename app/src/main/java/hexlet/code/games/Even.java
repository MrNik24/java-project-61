package hexlet.code.games;

import java.util.Random;

public class Even {
    public static String[] getQuestionAndAnswer() {
        Random random = new Random();
        int number = random.nextInt(100000);
        String correctAnswer;

        if (number % 2 == 0) {
            correctAnswer = "yes";
        } else {
            correctAnswer = "no";
        }

        return new String[] {String.valueOf(number), correctAnswer};
    }
}
