# Word Finder CLI Game

A lightweight, zero-dependency command-line word-guessing game written in Java. Guess the hidden 5-letter word within 6 attempts using positional letter feedback, track your win streak across rounds, and replay seamlessly in your terminal.

## Features

- **Accurate Wordle-Style Scoring:** Two-pass evaluation handles duplicate letters properly (`[G]`, `[Y]`, `[.]`).
- **Multi-Round Replay & Streaks:** Play consecutive rounds with automatic round count, win tally, and best streak tracking.
- **External Dictionary Support:** Loads 5-letter words from `words.txt` with a built-in fallback list.
- **Optional ANSI Colors:** Highlights `[G]` in green and `[Y]` in yellow, with `--no-color` and `NO_COLOR` support.
- **Input Validation:** Guards against wrong lengths, non-alphabetic entries, and unexpected EOF.
- **Zero External Dependencies:** Runs on standard Java 11+ (`javac` and `java`).

## Project Structure

    word-finder-cli/
    ├── .github/
    │   └── workflows/
    │       └── build.yml
    ├── src/
    │   └── WordFinderGame.java
    ├── .gitignore
    ├── README.md
    └── words.txt

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 11 or higher**
- **Git**

### Clone, Compile, and Run

**Windows (PowerShell):**

    git clone https://github.com/Tejasgiri29/word-finder-cli.git
    cd word-finder-cli
    javac -d out src\WordFinderGame.java
    java -cp out WordFinderGame

**macOS / Linux (Bash):**

    git clone https://github.com/Tejasgiri29/word-finder-cli.git
    cd word-finder-cli
    javac -d out src/WordFinderGame.java
    java -cp out WordFinderGame

### Customizing `words.txt` and Color Output

- **Custom word list:** Add one 5-letter alphabetic word per line in `words.txt` (case-insensitive). Blank lines and lines starting with `#` are ignored, duplicates are removed, and the game falls back to its built-in word list if `words.txt` is missing or contains no valid 5-letter words.
- **Disable ANSI colors:** Run with `--no-color` or set the `NO_COLOR` environment variable:

    java -cp out WordFinderGame --no-color

## How to Play

- Enter a **5-letter alphabetic word** on each attempt (case-insensitive).
- Use the feedback tags after each guess:
  - `[G]` — Correct letter in the **right** position.
  - `[Y]` — Correct letter in the **wrong** position.
  - `[.]` — Letter is **not** in the hidden word.

## Example Gameplay

    === WORD FINDER CLI ===
    Loaded 18 words | Colors: ON (--no-color to disable)
    Legend: [G] = Right spot | [Y] = Wrong spot | [.] = Not in word

    --- Round 1 ---
    Guess the 5-letter word. You have 6 attempts.

    Attempt 1/6 > crane
    Result:  C[.] R[.] A[Y] N[.] E[Y]

    Attempt 2/6 > plate
    Result:  P[G] L[G] A[G] T[.] E[Y]

    Attempt 3/6 > plant
    Result:  P[G] L[G] A[G] N[G] T[G]
    You found the word "PLANT" in 3 attempt(s)!

    Play again? (y/n) > n

    Thanks for playing! Won 1 of 1 round(s) | Best streak: 1