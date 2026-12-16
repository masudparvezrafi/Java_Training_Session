import java.util.ArrayList;
import java.util.Scanner;

public class QuizManager {

    // Points given for one correct answer at each difficulty.
    private static final int EASY_POINTS = 10;
    private static final int MEDIUM_POINTS = 20;
    private static final int HARD_POINTS = 30;

    private static final int MAX_CATEGORY_CHOICE = 3;
    private static final int MAX_DIFFICULTY_CHOICE = 3;

    private Scanner scanner;                 // reads what the user types
    private String playerName;               // the name typed when the program started
    private QuestionBank questionBank;       // supplies the questions
    private ScoreManager scoreManager;       // stores the high scores
    private boolean lifelineAvailable;       // false after the 50/50 is used
    private boolean quitRequested;           // true when the player typed 0 to leave the quiz
    private boolean[] hiddenOptions;         // true means that option is hidden

    // QuizManager needs a Scanner to talk to the user and the player's name.
    public QuizManager(Scanner scanner, String playerName) {
        this.scanner = scanner;
        this.playerName = playerName;
        questionBank = new QuestionBank();
        scoreManager = new ScoreManager();
    }

    // Returns the name of the person who is playing right now.
    public String getPlayerName() {
        return playerName;
    }

    // Starts one quiz session for the player whose name we already know,
    // then plays rounds until the player does not want to play again.
    public void startQuiz() {
        Player player = new Player(playerName);

        boolean playAgain = true;

        while (playAgain) {
            player.resetScore();                     // every round starts from 0
            // Choose the category and the difficulty.
            // 0 in the difficulty menu goes back to the category menu.
            // 0 in the category menu goes back to the main menu.
            String category = null;
            String difficulty = null;
            while (difficulty == null) {
                category = chooseCategory();
                if (category == null) {
                    return;                          // 0 = back to the main menu
                }
                difficulty = chooseDifficulty();     // null means 0 = back
            }

            ArrayList<Question> questions = questionBank.getQuestions(category, difficulty);

            lifelineAvailable = true;                // fresh lifeline for this round

            boolean finished = runQuestions(player, questions, difficulty);
            if (!finished) {
                return;                              // the player quit, nothing is saved
            }
            showResultSummary(player, difficulty, questions.size());

            // Save the result to the high-score file.
            scoreManager.addScore(player.getName(), player.getScore(), category, difficulty);

            playAgain = askPlayAgain();
        }
    }

    // Shows the category menu and returns the chosen category name.
    private String chooseCategory() {
        System.out.println();
        System.out.println("Choose a category:");
        System.out.println("1. Java");
        System.out.println("2. General Knowledge");
        System.out.println("3. Science");
        System.out.println("0. Back to the main menu");

        int choice = InputHelper.readInt(scanner, "Your choice (0-3): ", 0, MAX_CATEGORY_CHOICE);

        if (choice == 0) {
            return null;                    // null means "go back"
        } else if (choice == 1) {
            return QuestionBank.CATEGORY_JAVA;
        } else if (choice == 2) {
            return QuestionBank.CATEGORY_GENERAL;
        } else {
            return QuestionBank.CATEGORY_SCIENCE;
        }
    }

    // Shows the difficulty menu and returns the chosen difficulty name.
    private String chooseDifficulty() {
        System.out.println();
        System.out.println("Choose a difficulty:");
        System.out.println("1. Easy   (10 points per question)");
        System.out.println("2. Medium (20 points per question)");
        System.out.println("3. Hard   (30 points per question)");
        System.out.println("0. Back to the category menu");

        int choice = InputHelper.readInt(scanner, "Your choice (0-3): ", 0, MAX_DIFFICULTY_CHOICE);

        if (choice == 0) {
            return null;                    // null means "go back"
        } else if (choice == 1) {
            return QuestionBank.DIFFICULTY_EASY;
        } else if (choice == 2) {
            return QuestionBank.DIFFICULTY_MEDIUM;
        } else {
            return QuestionBank.DIFFICULTY_HARD;
        }
    }

    // Asks every question one by one, checks the answer and updates the score.
    // Returns true when all questions were answered, or false when the player
    // typed 0 to quit in the middle of the quiz.
    private boolean runQuestions(Player player, ArrayList<Question> questions, String difficulty) {
        int questionNumber = 1;
        quitRequested = false;

        for (Question q : questions) {
            System.out.println();
            System.out.println("Question " + questionNumber + " of " + questions.size()
                    + "  (" + difficulty + ")");
            System.out.println(q.getText());

            // No option is hidden at the start of a question.
            hiddenOptions = new boolean[4];

            printOptions(q);
            boolean lifelineUsed = askLifeline(q);

            // The player typed 0 at the lifeline question: leave the quiz.
            if (quitRequested) {
                System.out.println("Quiz stopped. Going back to the main menu.");
                return false;
            }

            // If the lifeline was used, show only the remaining options again.
            if (lifelineUsed) {
                System.out.println("Remaining options:");
                printOptions(q);
            }

            char answer = InputHelper.readAnswer(scanner, "Your answer (A/B/C/D, or 0 to quit): ");

            // The player typed 0: leave the quiz. The unfinished score is not saved.
            if (answer == '0') {
                System.out.println("Quiz stopped. Going back to the main menu.");
                return false;
            }

            if (q.isCorrect(answer)) {
                int points = getPointsFor(difficulty);
                player.addPoints(points);
                System.out.println("Correct! You get " + points + " points.");
            } else {
                System.out.println("Wrong! The correct answer is " + q.getCorrectLetter()
                        + ". " + q.getCorrectOptionText());
            }

            questionNumber++;
        }

        return true;    // all questions were answered
    }

    // Prints all visible options of a question as A., B., C., D..
    // Options hidden by the 50/50 lifeline are skipped.
    private void printOptions(Question q) {
        ArrayList<String> options = q.getOptions();
        char letter = 'A';

        for (int i = 0; i < options.size(); i++) {
            if (!hiddenOptions[i]) {
                System.out.println(letter + ". " + options.get(i));
            }
            letter++;
        }
    }

    // Asks whether the player wants to use the 50/50 lifeline (only once).
    // Returns true when the lifeline was used.
    private boolean askLifeline(Question q) {
        if (!lifelineAvailable) {
            return false;
        }

        System.out.print("Use the 50/50 lifeline? (Y = yes, N = no, 0 = quit the quiz): ");
        String choice = scanner.nextLine().trim().toUpperCase();

        // 0 means the player wants to leave the quiz.
        if (choice.equals("0")) {
            quitRequested = true;
            return false;
        }

        if (!choice.equals("Y")) {
            return false;
        }

        int correctIndex = q.getCorrectIndex();
        int hiddenCount = 0;

        // Hide the first two options that are NOT the correct answer.
        for (int i = 0; i < 4 && hiddenCount < 2; i++) {
            if (i != correctIndex) {
                hiddenOptions[i] = true;
                hiddenCount++;
            }
        }

        lifelineAvailable = false;
        System.out.println("50/50 used! Two wrong options were removed.");
        return true;
    }

    // Returns the points a correct answer is worth for the given difficulty.
    private int getPointsFor(String difficulty) {
        if (difficulty.equals(QuestionBank.DIFFICULTY_EASY)) {
            return EASY_POINTS;
        } else if (difficulty.equals(QuestionBank.DIFFICULTY_MEDIUM)) {
            return MEDIUM_POINTS;
        } else {
            return HARD_POINTS;
        }
    }

    // Shows the final result: score, percentage and a rating message.
    private void showResultSummary(Player player, String difficulty, int numberOfQuestions) {
        int fullScore = numberOfQuestions * getPointsFor(difficulty);
        int percent = (int) Math.round((player.getScore() * 100.0) / fullScore);

        System.out.println();
        System.out.println("========== QUIZ RESULT ==========");
        System.out.println("Player     : " + player.getName());
        System.out.println("Final score: " + player.getScore() + " out of " + fullScore);
        System.out.println("Percentage : " + percent + "%");
        System.out.println("Rating     : " + getRating(percent));
        System.out.println("=================================");
    }

    // Returns a rating message based on the percentage of correct answers.
    private String getRating(int percent) {
        if (percent >= 90) {
            return "Excellent! You are a quiz champion!";
        } else if (percent >= 70) {
            return "Very good! Keep it up!";
        } else if (percent >= 50) {
            return "Good, but you can do better.";
        } else {
            return "Keep practicing, you will improve!";
        }
    }

    // Asks the player whether they want to play another round.
    private boolean askPlayAgain() {
        System.out.println();
        System.out.print("Play again? (Y = yes, N or 0 = back to the main menu): ");
        String choice = scanner.nextLine().trim().toUpperCase();
        boolean again = choice.equals("Y");

        if (again) {
            System.out.println("Here we go again, good luck!");
        }
        return again;
    }

    // Shows the high-score table stored in the text file, then waits for Enter.
    public void showHighScores() {
        scoreManager.showHighScores();
        System.out.println();
        InputHelper.waitForBack(scanner);
    }

    // Shows the How to Play instructions, then waits for Enter.
    public void showHowToPlay() {
        System.out.println();
        System.out.println("---------- HOW TO PLAY ----------");
        System.out.println();
        System.out.println("GOAL");
        System.out.println("  Answer as many questions correctly as you can to get a high score.");
        System.out.println();
        System.out.println("STEPS");
        System.out.println("  1. When the program starts, type your name.");
        System.out.println("  2. In the main menu choose 1 (Start Quiz).");
        System.out.println("  3. Choose a category: Java, General Knowledge or Science.");
        System.out.println("  4. Choose a difficulty: Easy, Medium or Hard.");
        System.out.println("  5. You get 5 questions. Type A, B, C or D and press Enter.");
        System.out.println();
        System.out.println("SCORING");
        System.out.println("  Easy   = " + EASY_POINTS + " points per correct answer (maximum " + (5 * EASY_POINTS) + ")");
        System.out.println("  Medium = " + MEDIUM_POINTS + " points per correct answer (maximum " + (5 * MEDIUM_POINTS) + ")");
        System.out.println("  Hard   = " + HARD_POINTS + " points per correct answer (maximum " + (5 * HARD_POINTS) + ")");
        System.out.println("  A wrong answer gives 0 points. No points are taken away.");
        System.out.println();
        System.out.println("50/50 LIFELINE");
        System.out.println("  Before each question you are asked if you want to use it.");
        System.out.println("  Type Y to remove two wrong options. N skips it. 0 quits the quiz.");
        System.out.println("  You can use the lifeline only ONCE in each round.");
        System.out.println();
        System.out.println("RATING (based on your percentage)");
        System.out.println("  90% or more : Excellent");
        System.out.println("  70% to 89%  : Very good");
        System.out.println("  50% to 69%  : Good");
        System.out.println("  Below 50%   : Keep practicing");
        System.out.println();
        System.out.println("GOING BACK");
        System.out.println("  Every menu has a 0 option to go back. During a quiz, type 0 to quit");
        System.out.println("  the round. A round you quit is not saved in the high scores.");
        System.out.println();
        System.out.println("HIGH SCORES");
        System.out.println("  After each round your score is saved in highscores.txt.");
        System.out.println("  Only the best 5 scores are kept.");
        System.out.println("  See them with option 2 (View High Scores) in the main menu.");
        System.out.println();
        System.out.println("---------------------------------");
        InputHelper.waitForBack(scanner);
    }
}
