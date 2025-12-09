package Algorithms;



public class Sannvirdi {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int numberOfContestants = io.getInt(); // Read number of contestants

        String[] names = new String[numberOfContestants]; // Array to store contestant names
        int[] guesses = new int[numberOfContestants]; // Array to store contestant guesses

        for (int i = 0; i < numberOfContestants; i++) { // Read each contestant's name and guess
            names[i] = io.getWord();   // Read contestant name
            guesses[i] = io.getInt();  // Read contestant guess
        }

        int numberOfIdeas = io.getInt();

        for (int i = 0; i < numberOfIdeas; i++) { // For each idea
            int idea = io.getInt(); // Read the idea value

            int bestGuess = -1; // Initialize best guess to -1 (indicating no valid guess yet)
            String winnerName = ":("; // Default winner name if no valid guess

            for (int j = 0; j < numberOfContestants; j++) { // Check each contestant's guess
                if (guesses[j] <= idea && guesses[j] > bestGuess) { // If the guess is valid and better than the current best
                    bestGuess = guesses[j]; // Update best guess
                    winnerName = names[j]; // Update winner name
                }
            }

            io.println(winnerName);
        }

        io.flush();
    }
}

