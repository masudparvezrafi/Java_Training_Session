import java.util.InputMismatchException;
import java.util.Scanner;

public class InputHelper {

    // Reads a whole number from the user between min and max.
    // If the user types letters or symbols, we catch the error and ask again,
    // so the program never crashes on bad input.
    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        int number = 0;
        boolean valid = false;

        while (!valid) {
            exitIfInputClosed(scanner);
            System.out.print(prompt);
            try {
                number = scanner.nextInt();

                // Accept the number only if it is inside the allowed range.
                if (number >= min && number <= max) {
                    valid = true;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } catch (InputMismatchException e) {
                // This happens when the user types a letter or symbol.
                System.out.println("Invalid input. Please type a number.");
            } finally {
                // nextInt does NOT eat the Enter key, so we remove it here.
                scanner.nextLine();
            }
        }
        return number;
    }

    // Reads one line of text and makes sure it is not empty.
    public static String readText(Scanner scanner, String prompt) {
        String text = "";
        boolean valid = false;

        while (!valid) {
            exitIfInputClosed(scanner);
            System.out.print(prompt);
            text = scanner.nextLine().trim();   // trim removes extra spaces

            if (!text.isEmpty()) {
                valid = true;
            } else {
                System.out.println("This cannot be empty. Please try again.");
            }
        }
        return text;
    }

    // Reads one answer letter (A, B, C or D).
    // The user can also type 0, which means "go back / quit the quiz".
    public static char readAnswer(Scanner scanner, String prompt) {
        char letter = ' ';
        boolean valid = false;

        while (!valid) {
            exitIfInputClosed(scanner);
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toUpperCase();

            // A valid answer is exactly one character: A, B, C, D or 0 (back).
            if (line.length() == 1
                    && ((line.charAt(0) >= 'A' && line.charAt(0) <= 'D') || line.charAt(0) == '0')) {
                letter = line.charAt(0);
                valid = true;
            } else {
                System.out.println("Please type A, B, C or D (or 0 to quit the quiz).");
            }
        }
        return letter;
    }

    // Pauses the screen until the user types 0 to go back. We use it after
    // showing the high scores or the instructions, so the text stays on the
    // screen and the main menu does not scroll it away immediately.
    public static void waitForBack(Scanner scanner) {
        boolean back = false;

        while (!back) {
            exitIfInputClosed(scanner);
            System.out.print("Type 0 and press Enter to go back to the main menu: ");
            String line = scanner.nextLine().trim();

            if (line.equals("0")) {
                back = true;
            } else {
                System.out.println("Please type 0 to go back.");
            }
        }
    }

    // Stops the program cleanly if no more input is available (for example
    // when the user closes the console). This prevents a crash (exception).
    private static void exitIfInputClosed(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No more input available. Exiting the game. Goodbye!");
            System.exit(0);
        }
    }
}