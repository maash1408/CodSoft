

import java.util.Random;
import java.util.Scanner;

public class NumberGame {
	private static final int MAXIMUM_NUMBER = 100;
	private static final int MAXIMUM_ATTEMPTS = 7;
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Random random = new Random();
		int successes = 0, totalRounds = 0;
        char playAgain = 'y';
        while (playAgain == 'y' || playAgain == 'Y') {
            totalRounds++;
            int goalNumber = random.nextInt(MAXIMUM_NUMBER) + 1;
            int attempts = 0;
            System.out.println("Round " + totalRounds + ": Guess the number between 1 and " + MAXIMUM_NUMBER + ".");
            while (attempts < MAXIMUM_ATTEMPTS) {
                System.out.print("Your guess: ");
                int guess = scan.nextInt();
                attempts++;
                if (guess == goalNumber) {
                    System.out.println("Correct! Attempts: " + attempts);
                    successes++;
                    break; 
                } 
                else if (guess > goalNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
            }

            if (attempts == MAXIMUM_ATTEMPTS) {
                System.out.println("Out of attempts! The number was: " + goalNumber);
            }

            printScore(successes, totalRounds);
            System.out.print("Wanna play again? (y/n): ");
            playAgain = scan.next().charAt(0);
            scan.nextLine(); 
        }

        System.out.println("Thank you for playing! Your final score: " + successes + " out of " + totalRounds + ".");
        scan.close();
    }

    private static void printScore(int successes, int totalRounds) {
        System.out.println("Score: " + successes + " / " + totalRounds);
    }
}
