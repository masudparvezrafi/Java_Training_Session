import java.util.ArrayList;

public class Question {

    private String category;             // which category this question belongs to
    private String difficulty;           // Easy, Medium or Hard
    private String text;                 // the question text shown to the player
    private ArrayList<String> options;   // 4 possible answers, kept in order A to D
    private char correctAnswer;          // the letter (A, B, C or D) that is correct

    // A Question must receive all its data when it is created.
    public Question(String category, String difficulty, String text,
                    ArrayList<String> options, char correctAnswer) {
        this.category = category;
        this.difficulty = difficulty;
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getText() {
        return text;
    }

    public ArrayList<String> getOptions() {
        return options;
    }

    // Returns the position of the correct option: 0, 1, 2 or 3.
    // 'A' - 'A' = 0, 'B' - 'A' = 1, and so on.
    public int getCorrectIndex() {
        return correctAnswer - 'A';
    }

    // Returns the letter of the correct option.
    public char getCorrectLetter() {
        return correctAnswer;
    }

    // Returns the text of the correct option, e.g. "Java Virtual Machine".
    public String getCorrectOptionText() {
        return options.get(getCorrectIndex());
    }

    // Returns true when the player's guess is the correct letter.
    public boolean isCorrect(char guess) {
        return guess == correctAnswer;
    }
}