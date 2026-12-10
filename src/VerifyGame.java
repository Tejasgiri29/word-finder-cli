import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class VerifyGame {
    public static void main(String[] args) throws Exception {
        testEvaluateGuess();
        testLoadWordBank();
        System.out.println("ALL VERIFICATION CHECKS PASSED.");
    }

    private static void testEvaluateGuess() {
        // Exact match
        assertEquals(
            "P[G] L[G] A[G] N[G] T[G]",
            WordFinderGame.evaluateGuess("PLANT", "PLANT", false),
            "Exact match should mark all letters [G]"
        );

        // Duplicate guess letters when secret has only one copy:
        // Secret "PLANT" has one 'A'; in guess "AAZAA", index 2 matches [G],
        // leaving 0 'A's for indices 0, 1, 3, 4.
        assertEquals(
            "A[.] A[.] Z[.] A[G] A[.]",
            WordFinderGame.evaluateGuess("AAZAA", "PLANT", false),
            "Duplicate guess letters should not over-award [Y]"
        );

        // Secret has two 'E's ("EAGLE"), guess has two 'E's ("SPEED"):
        // index 2 'E' is [G], index 3 'E' is [Y] because one 'E' remains unmatched.
        assertEquals(
            "S[.] P[.] E[G] E[Y] D[.]",
            WordFinderGame.evaluateGuess("SPEED", "EAGLE", false),
            "Remaining secret duplicate letter should award [Y]"
        );
    }

    private static void testLoadWordBank() throws Exception {
        Path tempFile = Files.createTempFile("word-finder-test-", ".txt");
        try {
            String content = String.join(
                System.lineSeparator(),
                "# comment line",
                "",
                "  crane ",
                "CRANE",
                "toolong",
                "abc",
                "12345",
                "blaze"
            );
            Files.writeString(tempFile, content, StandardCharsets.UTF_8);

            List<String> loaded = WordFinderGame.loadWordBank(tempFile);
            assertEquals(
                List.of("CRANE", "BLAZE"),
                loaded,
                "Should normalize case, ignore comments/blanks/invalid words, and deduplicate"
            );

            Path missingFile = Path.of("nonexistent-dictionary-12345.txt");
            assertEquals(
                WordFinderGame.FALLBACK_WORDS,
                WordFinderGame.loadWordBank(missingFile),
                "Should fall back to FALLBACK_WORDS when file does not exist"
            );
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError(
                message + " | expected=<" + expected + "> but was=<" + actual + ">"
            );
        }
    }
}