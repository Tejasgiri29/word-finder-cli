import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class WordFinderGame {
    private static final int WORD_LENGTH = 5;
    private static final int MAX_ATTEMPTS = 6;
    private static final Path DICTIONARY_PATH = Path.of("words.txt");

    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";

    private static final List<String> FALLBACK_WORDS = List.of(
        "APPLE", "BRAIN", "CLOUD", "DANCE", "EAGLE",
        "FLAME", "GRAPE", "HOUSE", "LIGHT", "MANGO",
        "OCEAN", "PLANT", "QUEST", "RIVER", "STONE",
        "TIGER", "WATER", "WORLD"
    );

    public static void main(String[] args) {
        boolean useColor = resolveColorEnabled(args);
        List<String> wordBank = loadWordBank(DICTIONARY_PATH);

        Random random = new Random();
        int roundsPlayed = 0;
        int roundsWon = 0;
        int currentStreak = 0;
        int bestStreak = 0;

        System.out.println("=== WORD FINDER CLI ===");
        System.out.printf("Loaded %d words | Colors: %s%n", wordBank.size(), useColor ? "ON (--no-color to disable)" : "OFF");
        System.out.println("Legend: [G] = Right spot | [Y] = Wrong spot | [.] = Not in word");

        try (Scanner scanner = new Scanner(System.in)) {
            do {
                roundsPlayed++;
                System.out.printf("%n--- Round %d ---%n", roundsPlayed);
                if (playRound(scanner, random, wordBank, useColor)) {
                    roundsWon++;
                    currentStreak++;
                    if (currentStreak > bestStreak) {
                        bestStreak = currentStreak;
                    }
                } else {
                    currentStreak = 0;
                }
            } while (askPlayAgain(scanner));
        }

        System.out.printf(
            "%nThanks for playing! Won %d of %d round(s) | Best streak: %d%n",
            roundsWon,
            roundsPlayed,
            bestStreak
        );
    }

    private static boolean resolveColorEnabled(String[] args) {
        if (System.getenv("NO_COLOR") != null) {
            return false;
        }
        for (String arg : args) {
            if ("--no-color".equalsIgnoreCase(arg)) {
                return false;
            }
        }
        return true;
    }

    private static List<String> loadWordBank(Path path) {
        if (!Files.isRegularFile(path)) {
            return FALLBACK_WORDS;
        }
        try {
            Set<String> uniqueWords = new LinkedHashSet<>();
            for (String rawLine : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                String line = rawLine.trim().toUpperCase();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                if (line.length() == WORD_LENGTH && line.matches("[A-Z]+")) {
                    uniqueWords.add(line);
                }
            }
            return uniqueWords.isEmpty() ? FALLBACK_WORDS : new ArrayList<>(uniqueWords);
        } catch (IOException e) {
            return FALLBACK_WORDS;
        }
    }

    private static boolean playRound(Scanner scanner, Random random, List<String> wordBank, boolean useColor) {
        String secretWord = wordBank.get(random.nextInt(wordBank.size()));
        int wordLength = secretWord.length();

        System.out.printf("Guess the %d-letter word. You have %d attempts.%n", wordLength, MAX_ATTEMPTS);

        int attempt = 0;
        while (attempt < MAX_ATTEMPTS) {
            System.out.printf("%nAttempt %d/%d > ", attempt + 1, MAX_ATTEMPTS);
            if (!scanner.hasNextLine()) {
                return false;
            }
            String guess = scanner.nextLine().trim().toUpperCase();

            if (guess.length() != wordLength || !guess.matches("[A-Z]+")) {
                System.out.printf("Please enter a valid %d-letter alphabetic word.%n", wordLength);
                continue;
            }

            attempt++;
            System.out.println("Result:  " + evaluateGuess(guess, secretWord, useColor));

            if (guess.equals(secretWord)) {
                System.out.printf("You found the word \"%s\" in %d attempt(s)!%n", secretWord, attempt);
                return true;
            }
        }

        System.out.printf("%nOut of attempts! The word was \"%s\".%n", secretWord);
        return false;
    }

    private static boolean askPlayAgain(Scanner scanner) {
        while (true) {
            System.out.printf("%nPlay again? (y/n) > ");
            if (!scanner.hasNextLine()) {
                return false;
            }
            String answer = scanner.nextLine().trim().toUpperCase();
            if (answer.equals("Y") || answer.equals("YES")) {
                return true;
            }
            if (answer.equals("N") || answer.equals("NO")) {
                return false;
            }
            System.out.println("Please enter 'y' or 'n'.");
        }
    }

    private static String evaluateGuess(String guess, String secret, boolean useColor) {
        int len = secret.length();
        String[] tokens = new String[len];
        int[] remainingCounts = new int[26];

        // Pass 1: Mark exact matches [G] and count unmatched secret letters
        for (int i = 0; i < len; i++) {
            char g = guess.charAt(i);
            char s = secret.charAt(i);
            if (g == s) {
                tokens[i] = formatToken(g + "[G]", ANSI_GREEN, useColor);
            } else {
                remainingCounts[s - 'A']++;
            }
        }

        // Pass 2: Mark misplaced matches [Y] only when unmatched copies remain
        for (int i = 0; i < len; i++) {
            if (tokens[i] != null) {
                continue;
            }
            char g = guess.charAt(i);
            int idx = g - 'A';
            if (remainingCounts[idx] > 0) {
                tokens[i] = formatToken(g + "[Y]", ANSI_YELLOW, useColor);
                remainingCounts[idx]--;
            } else {
                tokens[i] = g + "[.]";
            }
        }

        return String.join(" ", tokens);
    }

    private static String formatToken(String text, String ansiCode, boolean useColor) {
        return useColor ? ansiCode + text + ANSI_RESET : text;
    }
}