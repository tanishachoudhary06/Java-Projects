package SimpleProjects;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1; // 1 to 100
        int userGuess = 0;
        int attempts = 0;

        System.out.println("===== Number Guessing Game =====");
        System.out.println("Guess a number between 1 and 100");

        while (userGuess != numberToGuess) {

            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too Low! Try again.");
            } 
            else if (userGuess > numberToGuess) {
                System.out.println("Too High! Try again.");
            } 
            else {
                System.out.println(" Congratulations! You guessed the number!");
                System.out.println("Total attempts: " + attempts);
            }
        }

        scanner.close();
    }
}