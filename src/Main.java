import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
import java.util.random.RandomGenerator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void guessingGame() {
//        generate random number
        RandomGenerator randomGenerator = RandomGenerator.getDefault();
        int randomNumber = randomGenerator.nextInt(1, 101);

//        Taking limited chances from user to guess the number
        int numberOfChances = 5;
        System.out.println("You have " + numberOfChances + " chances to guess the number between 1 to 100.");
        int attempts = 0;
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < numberOfChances; i++) {
            System.out.println("Guess the number between 1 to 100: ");
            int userGuess = scanner.nextInt();
            if (userGuess == randomNumber) {
                System.out.println("Congratulations! You guessed the correct number: " + randomNumber);
                break;
            } else if (userGuess < randomNumber) {
                System.out.println("Your guess is too low.");
            } else {
                System.out.println("Your guess is too high.");

            }
            attempts++;
            if (attempts == numberOfChances) {
                break;
            }
        }
        System.out.println("Sorry! You've used all your chances. The correct number was: " + randomNumber);


        System.out.println("Do you want to play again? if yes, press 'y' else 'n'");
        //    you want to play again
        String choice = scanner.next();
        if (choice.equalsIgnoreCase("y")) {
            guessingGame();
        } else {
            System.out.println("Thank you for playing! Goodbye!");
        }

    }
    public static void main(String[] args) {

        guessingGame();
    }
}