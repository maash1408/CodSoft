
import java.util.Random;
import java.util.Scanner;

public class NumberGame {
	private static final int MAX_NUMBER = 100;
	private static final int MAX_ATTEMPTS = 7;
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		int roundsWon = 0, totalRounds = 0;
        char playAgain = 'y';
        while (playAgain == 'y' || playAgain == 'Y') {
            totalRounds++;
            int targetNumber = random.nextInt(MAX_NUMBER) + 1;
            int attempts = 0;
            System.out.println("Round " + totalRounds + ": Guess the number between 1 and " + MAX_NUMBER + ".");
            while (attempts < MAX_ATTEMPTS) {
                System.out.print("Your guess: ");
                int guess = sc.nextInt();
                attempts++;
                if (guess == targetNumber) {
                    System.out.println("Correct! Attempts: " + attempts);
                    roundsWon++;
                    break; // Exit the present loop
                } 
                else if (guess > targetNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
            }

            if (attempts == MAX_ATTEMPTS) {
                System.out.println("Out of attempts! The number was: " + targetNumber);
            }

            printScore(roundsWon, totalRounds);
            System.out.print("Play again? (y/n): ");
            playAgain = sc.next().charAt(0);
            sc.nextLine(); // Consume newline left-over
        }

        System.out.println("Thanks for playing! Your final score: " + roundsWon + " out of " + totalRounds);
        sc.close();
    }

    private static void printScore(int roundsWon, int totalRounds) {
        System.out.println("Score: " + roundsWon + " / " + totalRounds);
    }
}
