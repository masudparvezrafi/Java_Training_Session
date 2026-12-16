public class Player {

    private String name;    // the player's name
    private int score;      // the player's total points in the current game

    // A Player is created with a name and a starting score of 0.
    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Adds points to the player's score after a correct answer.
    public void addPoints(int points) {
        score = score + points;
    }

    // Resets the score back to 0 at the start of a new round.
    public void resetScore() {
        score = 0;
    }
}