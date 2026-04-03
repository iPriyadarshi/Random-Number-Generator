import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    public static int getRandomNumber() {
        // Initialize static variables

        int min = 1; // Define the minimum range
        int max = 100; // Define the maximum range

        // Generate a random number in the range [min, max]
        Random random = new Random();
        int randNumber = random.nextInt((max - min) + 1) + min;
        return randNumber;
    }

    // Method to provide hints based on the user's guess
    public static String giveHint(int number, int guess) {
        if (guess > (number + 10) || guess < (number - 10)) {
            return "Cold";
        } else if (number == guess) {
            return "Right";
        } else {
            return "Hot";
        }
    }

    // Update the Method to run the guessing game
    public static void runGuess() {
        int secretNumber = getRandomNumber();
        int userGuess;
        String hint;

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter a number between 1 and 100: ");
                userGuess = scanner.nextInt();
                hint = giveHint(secretNumber, userGuess);
                
                if (hint.equals("Right")) {
                    System.out.println("You guessed it Right!");
                    break;
                } else {
                    System.out.println(hint);
                }
            }
        }
    }

    public static void main(String[] args) {
        runGuess();
    }
}
