import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        boolean playAgain = true;
        int totalScore = 0;

        System.out.println("=================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("=================================");

        while (playAgain) {

            int secretNumber = random.nextInt(100) + 1;
            int maxAttempts = 10;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            for (int attempt = 1; attempt <= maxAttempts; attempt++) {

                System.out.print("\nAttempt " + attempt + ": ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.next();
                    attempt--;
                    continue;
                }

                int guess = sc.nextInt();

                if (guess == secretNumber) {
                    System.out.println("Congratulations! Correct Guess.");
                    totalScore += (maxAttempts - attempt + 1) * 10;
                    guessed = true;
                    break;
                }

                else if (guess < secretNumber) {
                    System.out.println("Too Low!");
                }

                else {
                    System.out.println("Too High!");
                }
            }

            if (!guessed) {
                System.out.println("\nGame Over!");
                System.out.println("Correct Number: " + secretNumber);
            }

            System.out.println("Current Score: " + totalScore);

            System.out.print("\nPlay Again? (yes/no): ");
            String choice = sc.next();

            playAgain = choice.equalsIgnoreCase("yes");
        }

        System.out.println("\nFinal Score: " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}
