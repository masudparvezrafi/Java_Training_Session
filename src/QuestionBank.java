import java.util.ArrayList;

public class QuestionBank {

    // Category names used all over the program.
    public static final String CATEGORY_JAVA = "Java";
    public static final String CATEGORY_GENERAL = "General Knowledge";
    public static final String CATEGORY_SCIENCE = "Science";

    // Difficulty names used all over the program.
    public static final String DIFFICULTY_EASY = "Easy";
    public static final String DIFFICULTY_MEDIUM = "Medium";
    public static final String DIFFICULTY_HARD = "Hard";

    // Returns only the questions that match the chosen category and difficulty.
    // For example (Java, Easy) gives the 5 easy Java questions.
    public ArrayList<Question> getQuestions(String category, String difficulty) {
        // Build all 45 questions once.
        ArrayList<Question> all = new ArrayList<>();
        all.addAll(makeJavaQuestions());
        all.addAll(makeGeneralQuestions());
        all.addAll(makeScienceQuestions());

        // Keep only the questions of the chosen category AND difficulty.
        ArrayList<Question> chosen = new ArrayList<>();
        for (Question q : all) {
            if (q.getCategory().equals(category) && q.getDifficulty().equals(difficulty)) {
                chosen.add(q);
            }
        }
        return chosen;
    }

    // A small helper that builds one Question and adds it to the list.
    // It keeps the question data short and easy to read.
    private void addQuestion(ArrayList<Question> list, String category, String difficulty,
                             String text, String optionA, String optionB,
                             String optionC, String optionD, char correct) {
        ArrayList<String> options = new ArrayList<>();
        options.add(optionA);
        options.add(optionB);
        options.add(optionC);
        options.add(optionD);
        list.add(new Question(category, difficulty, text, options, correct));
    }

    // Creates 15 Java questions: 5 easy, 5 medium, 5 hard.
    private ArrayList<Question> makeJavaQuestions() {
        ArrayList<Question> java = new ArrayList<>();

        // --- Easy Java questions ---
        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_EASY, "What does JVM stand for?",
                "Java Virtual Machine", "Java Very Machine",
                "Java Version Manager", "Java Virtual Memory", 'A');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_EASY, "Which keyword is used to create a class?",
                "object", "main", "class", "new", 'C');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_EASY, "Which method is the entry point of a Java program?",
                "begin", "main", "start", "run", 'B');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_EASY, "Which command compiles a .java file?",
                "javac", "java", "jar", "compile", 'A');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_EASY, "What symbol ends a Java statement?",
                "dot", "colon", "semicolon", "comma", 'C');

        // --- Medium Java questions ---
        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_MEDIUM, "Which data type stores whole numbers?",
                "String", "double", "int", "boolean", 'C');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_MEDIUM, "How do you get the length of an array called arr?",
                "arr.size()", "arr.length", "length.arr", "arr.max()", 'B');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_MEDIUM, "Which loop always runs at least once?",
                "for", "while", "if", "do-while", 'D');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_MEDIUM, "Which keyword lets one class inherit from another?",
                "extends", "inherits", "with", "using", 'A');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_MEDIUM, "Which operator gives the remainder of a division?",
                "/", "%", "^", "&", 'B');

        // --- Hard Java questions ---
        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_HARD, "Which keyword exits a loop immediately?",
                "stop", "break", "exit", "continue", 'B');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_HARD, "What is the default value of an int field in a class?",
                "null", "1", "0", "-1", 'C');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_HARD, "Which of these is NOT a primitive data type?",
                "String", "char", "int", "boolean", 'A');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_HARD, "Which keyword makes a variable shared by all objects of a class?",
                "final", "private", "static", "public", 'C');

        addQuestion(java, CATEGORY_JAVA, DIFFICULTY_HARD, "Which exception happens when you divide an integer by zero?",
                "ArithmeticException", "NullPointerException",
                "FileNotFoundException", "NumberFormatException", 'A');

        return java;
    }

    // Creates 15 General Knowledge questions: 5 easy, 5 medium, 5 hard.
    private ArrayList<Question> makeGeneralQuestions() {
        ArrayList<Question> general = new ArrayList<>();

        // --- Easy General Knowledge questions ---
        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_EASY, "What is the capital city of France?",
                "London", "Paris", "Berlin", "Rome", 'B');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_EASY, "How many continents are there on Earth?",
                "5", "6", "7", "8", 'C');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_EASY, "Which planet is called the Red Planet?",
                "Mars", "Venus", "Jupiter", "Saturn", 'A');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_EASY, "How many colors are there in a rainbow?",
                "6", "7", "8", "5", 'B');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_EASY, "What do bees make?",
                "Milk", "Wool", "Honey", "Sugar", 'C');

        // --- Medium General Knowledge questions ---
        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_MEDIUM, "In which country is the Eiffel Tower?",
                "Germany", "Italy", "Spain", "France", 'D');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_MEDIUM, "How many days are there in a leap year?",
                "365", "366", "364", "360", 'B');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_MEDIUM, "Which is the largest ocean on Earth?",
                "Atlantic", "Indian", "Pacific", "Arctic", 'C');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_MEDIUM, "Who painted the Mona Lisa?",
                "Leonardo da Vinci", "Pablo Picasso",
                "Vincent van Gogh", "Michelangelo", 'A');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_MEDIUM, "What is the smallest continent?",
                "Europe", "Antarctica", "Australia", "Africa", 'C');

        // --- Hard General Knowledge questions ---
        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_HARD, "In which year did World War II end?",
                "1918", "1939", "1950", "1945", 'D');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_HARD, "What is the currency of Japan?",
                "Won", "Yen", "Yuan", "Ringgit", 'B');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_HARD, "In which ancient country was paper first made?",
                "Egypt", "Greece", "China", "India", 'C');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_HARD, "Who was the first person to walk on the Moon?",
                "Neil Armstrong", "Buzz Aldrin",
                "Yuri Gagarin", "John Glenn", 'A');

        addQuestion(general, CATEGORY_GENERAL, DIFFICULTY_HARD, "What is the smallest country in the world?",
                "Monaco", "Malta", "Vatican City", "Luxembourg", 'C');

        return general;
    }

    // Creates 15 Science questions: 5 easy, 5 medium, 5 hard.
    private ArrayList<Question> makeScienceQuestions() {
        ArrayList<Question> science = new ArrayList<>();

        // --- Easy Science questions ---
        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_EASY, "Which gas do plants take in from the air?",
                "Oxygen", "Carbon dioxide", "Nitrogen", "Hydrogen", 'B');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_EASY, "What is the chemical formula of water?",
                "H2O", "O2", "CO2", "NaCl", 'A');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_EASY, "How many legs does a spider have?",
                "6", "4", "8", "10", 'C');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_EASY, "Which organ pumps blood around the body?",
                "Brain", "Heart", "Liver", "Lungs", 'B');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_EASY, "What is the closest star to Earth?",
                "The Sun", "The Moon", "Sirius", "The North Star", 'A');

        // --- Medium Science questions ---
        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_MEDIUM, "Which force pulls objects towards the Earth?",
                "Gravity", "Magnetism", "Friction", "Energy", 'A');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_MEDIUM, "Which gas do humans breathe in to live?",
                "Carbon dioxide", "Nitrogen", "Oxygen", "Hydrogen", 'C');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_MEDIUM, "At what temperature does water freeze (in Celsius)?",
                "100", "0", "32", "-10", 'B');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_MEDIUM, "Which part of a plant makes food?",
                "Root", "Flower", "Stem", "Leaf", 'D');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_MEDIUM, "Which unit measures electric current?",
                "Volt", "Ampere", "Ohm", "Watt", 'B');

        // --- Hard Science questions ---
        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_HARD, "What is the approximate speed of light?",
                "300,000 km per second", "150,000 km per second",
                "30,000 km per second", "3,000 km per second", 'A');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_HARD, "Which scientist developed the theory of relativity?",
                "Isaac Newton", "Albert Einstein", "Galileo Galilei", "Nikola Tesla", 'B');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_HARD, "What is the chemical formula of table salt?",
                "H2O", "NaOH", "KCl", "NaCl", 'D');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_HARD, "Which blood group is the universal donor?",
                "AB+", "B-", "O-", "A+", 'C');

        addQuestion(science, CATEGORY_SCIENCE, DIFFICULTY_HARD, "Which particle carries a negative electric charge?",
                "Proton", "Neutron", "Electron", "Nucleus", 'C');

        return science;
    }
}