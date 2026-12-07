import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class WordFinderGame {
    private static final int MAX_ATTEMPTS = 6;
    private static final List<String> WORD_BANK = List.of(
        "APPLE", "BRAIN", "CLOUD", "DANCE", "EAGLE",
        "FLAME", "GRAPE", "HOUSE", "LIGHT", "MANGO",
        "OCEAN", "PLANT", "QUEST", "RIVER", "STONE",
        "TIGER", "WATER", "WORLD"
    );

    public static void main(String[] args) {
        Random random = new Random();
        String secretWord = WORD_BANK.get(random.nextInt(WORD_BANK.size()));
        int wordLength = secretWord.length();

        System.out.println("=== WORD FINDER CLI ===");
        System.out.printf("Guess the %d-letter word. You have %d attempts.%n", wordLength, MAX_ATTEMPTS);
        System.out.println("Legend: [G] = Right spot | [Y] = Wrong spot | [.] = Not in word");

        try (Scanner scanner = new Scanner(System.in)) {
            int attempt = 0;
            while (attempt < MAX_ATTEMPTS) {
                System.out.printf("%nAttempt %d/%d > ", attempt + 1, MAX_ATTEMPTS);
                if (!scanner.hasNextLine()) {
                    break;
                }
                String guess = scanner.nextLine().trim().toUpperCase();

                if (guess.length() != wordLength || !guess.matches("[A-Z]+")) {
                    System.out.printf("Please enter a valid %d-letter alphabetic word.%n", wordLength);
                    continue;
                }

                attempt++;
                System.out.println("Result:  " + evaluateGuess(guess, secretWord));

                if (guess.equals(secretWord)) {
                    System.out.printf("You found the word \"%s\" in %d attempt(s)!%n", secretWord, attempt);
                    return;
                }
            }

            System.out.printf("%nOut of attempts! The word was \"%s\".%n", secretWord);
        }
    }

    private static String evaluateGuess(String guess, String secret) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < secret.length(); i++) {
            char c = guess.charAt(i);
            if (c == secret.charAt(i)) {
                result.append(c).append("[G] ");
            } else if (secret.indexOf(c) != -1) {
                result.append(c).append("[Y] ");
            } else {
                result.append(c).append("[.] ");
            }
        }
        return result.toString().trim();
    }
}