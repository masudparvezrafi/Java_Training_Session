import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ScoreManager {

    private static final String FILE_NAME = "highscores.txt";   // the file that stores scores
    private static final int MAX_ENTRIES = 5;                   // keep only the best 5 scores

    // Adds a new score to the file and keeps only the best MAX_ENTRIES scores.
    public void addScore(String name, int score, String category, String difficulty) {
        // 1. Read the old scores from the file.
        ArrayList<HighScoreEntry> entries = loadEntries();

        // 2. Add the new score.
        entries.add(new HighScoreEntry(name, score, category, difficulty));

        // 3. Sort the list from highest to lowest score.
        sortEntries(entries);

        // 4. Remove extra entries so only the best 5 remain.
        while (entries.size() > MAX_ENTRIES) {
            entries.remove(entries.size() - 1);
        }

        // 5. Write the whole list back to the file.
        saveEntries(entries);
    }

    // Reads all entries from the text file into an ArrayList.
    public ArrayList<HighScoreEntry> loadEntries() {
        ArrayList<HighScoreEntry> entries = new ArrayList<>();

        // try-with-resources closes the file automatically when we are done.
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line = reader.readLine();
            while (line != null) {
                HighScoreEntry entry = makeEntry(line);
                if (entry != null) {
                    entries.add(entry);
                }
                line = reader.readLine();
            }
        } catch (IOException e) {
            // The file may not exist yet (first run). That is not an error.
        }

        return entries;
    }

    // Writes all entries to the text file, overwriting the old content.
    private void saveEntries(ArrayList<HighScoreEntry> entries) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (HighScoreEntry entry : entries) {
                writer.write(entry.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save high scores: " + e.getMessage());
        }
    }

    // Converts one file line like "Rafi,150,Java,Hard" into an entry object.
    // Returns null when the line has the wrong shape.
    private HighScoreEntry makeEntry(String line) {
        String[] parts = line.split(",");

        // A good line must have exactly 4 parts.  name,score,category,difficulty
        if (parts.length != 4) {
            return null;
        }

        try {
            int score = Integer.parseInt(parts[1]);
            return new HighScoreEntry(parts[0], score, parts[2], parts[3]);
        } catch (NumberFormatException e) {
            // The file line was broken, so we simply skip it.
            return null;
        }
    }

    // Sorts the entries from highest score to lowest using selection sort.
    private void sortEntries(ArrayList<HighScoreEntry> entries) {
        for (int i = 0; i < entries.size() - 1; i++) {
            int biggest = i;

            // Find the index of the entry with the highest score from i onwards.
            for (int j = i + 1; j < entries.size(); j++) {
                if (entries.get(j).getScore() > entries.get(biggest).getScore()) {
                    biggest = j;
                }
            }

            // Swap the entry at position i with the biggest entry found.
            HighScoreEntry temp = entries.get(i);
            entries.set(i, entries.get(biggest));
            entries.set(biggest, temp);
        }
    }

    // Prints the whole high-score table to the screen.
    public void showHighScores() {
        ArrayList<HighScoreEntry> entries = loadEntries();

        System.out.println();
        System.out.println("---------- HIGH SCORES ----------");
        // Show which file the scores are read from (it is saved in the folder
        // where the program is started).
        System.out.println("File: " + new File(FILE_NAME).getAbsolutePath());
        System.out.println();

        if (entries.isEmpty()) {
            System.out.println("No scores saved yet. Play a quiz to make one!");
            System.out.println("------------------------------------------");
            return;
        }

        // Print every entry with its rank, starting from 1.
        for (int i = 0; i < entries.size(); i++) {
            HighScoreEntry e = entries.get(i);
            System.out.println((i + 1) + ". " + e.getName()
                    + "  -  " + e.getScore() + " points  ("
                    + e.getCategory() + ", " + e.getDifficulty() + ")");
        }

        System.out.println("------------------------------------------");
    }
}