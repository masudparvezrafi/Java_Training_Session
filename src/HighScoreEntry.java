public class HighScoreEntry {

    private String name;         // player name
    private int score;           // points earned
    private String category;     // category that was played
    private String difficulty;   // difficulty that was played

    // One high-score entry stores all four pieces of information.
    public HighScoreEntry(String name, int score, String category, String difficulty) {
        this.name = name;
        this.score = score;
        this.category = category;
        this.difficulty = difficulty;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public String getCategory() {
        return category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    // Converts this entry into one line for saving in the text file.
    // Example line: "Rafi,150,Java,Hard"
    public String toFileLine() {
        return name + "," + score + "," + category + "," + difficulty;
    }
}