import java.util.Scanner;

public class Main {

    // The program starts here. This is the main entry point.
    public static void main(String[] args) {
        // Show a welcome banner when the program starts.
        System.out.println("====================================");
        System.out.println("        JAVA QUIZ GAME");
        System.out.println("====================================");
        System.out.println("Please enter your name to start playing");


        // Create the Scanner that reads what the user types.
        Scanner scanner = new Scanner(System.in);

        // Ask for the player's name first, before the menu appears.
        System.out.println();
        String playerName = InputHelper.readText(scanner, "Please enter your name first: ");
        System.out.println();
        System.out.println("Welcome, " + playerName + "! Let's play.");

        // The QuizManager receives the scanner and the player's name.
        QuizManager quizManager = new QuizManager(scanner, playerName);

        boolean running = true;

        // Show the menu again and again until the user chooses Exit.
        while (running) {
            showMenu(quizManager.getPlayerName());

            // Read a choice between 1 and 4. Bad input is handled inside.
            int choice = InputHelper.readInt(scanner, "Enter your choice (1-4): ", 1, 4);

            if (choice == 1) {
                quizManager.startQuiz();        // play a round of the quiz
            } else if (choice == 2) {
                quizManager.showHighScores();   // show saved scores
            } else if (choice == 3) {
                quizManager.showHowToPlay();    // show the instructions
            } else {
                running = false;                // choice 4 = exit
            }
        }

        // Thank the user and close the scanner to free resources.
        System.out.println();
        System.out.println("Thanks for playing! Goodbye.");
        scanner.close();
    }

    // Prints the main menu options on the screen, including who is playing now.
    private static void showMenu(String playerName) {
        System.out.println();
        System.out.println("---------- MAIN MENU ----------");
        System.out.println("Current player: " + playerName);
        System.out.println("1. Start Quiz");
        System.out.println("2. View High Scores");
        System.out.println("3. How to Play");
        System.out.println("4. Exit");
        System.out.println("-------------------------------");
    }
}
