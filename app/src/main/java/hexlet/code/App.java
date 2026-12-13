package hexlet.code;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");

        String choice = scanner.next();

        switch (choice) {
            case "1":
                System.out.println("Welcome to the Brain Games!");
                System.out.println("May I have your name?");
                String userName = scanner.next();
                System.out.println("Hello, " + userName + "!");
                break;

            case "2":
                Engine.play("even", scanner);
                break;

            case "3":
                Engine.play("calc", scanner);
                break;

            case "4":
                Engine.play("gcd", scanner);
                break;

            case "5":
                Engine.play("progression", scanner);
                break;

            case "6":
                Engine.play("prime", scanner);
                break;

            case "0":
                break;

            default:
                System.out.println("Unknown game number!");
        }
    }
}
