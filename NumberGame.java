import java.util.Random;
import java.util.Scanner;
public class NumberGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;
        while (playAgain) {
            int number = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessed = false;
            System.out.println("\n===== NUMBER GUESSING GAME =====");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("Maximum Attempts: " + maxAttempts);
            while (attempts < maxAttempts) {
                System.out.print("Enter Guess: ");
                int guess = input.nextInt();
                attempts++;
                if (guess > number) {
                    System.out.println("Too High!");
                } else if (guess < number) {
                    System.out.println("Too Low!");
                } else {
                    guessed = true;
                    System.out.println("Congratulations!");
                    System.out.println("Correct Number: " + number);
                    System.out.println("Attempts Used: " + attempts);
                    break;
                }
                System.out.println("Attempts Left: " + (maxAttempts - attempts));
            }
            if (!guessed) {
                System.out.println("Game Over!");
                System.out.println("Correct Number was: " + number);
            }
            System.out.print("Play Again? (yes/no): ");
            String answer = input.next();
            if (!answer.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }
        System.out.println("Thank you for playing!");
        input.close();
    }
}
