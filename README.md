# Word Finder CLI Game

A lightweight, zero-dependency command-line word-guessing game written in Java. Guess the hidden 5-letter word within 6 attempts using positional letter feedback, track your win streak across rounds, and replay seamlessly in your terminal.

## Features

- **Accurate Wordle-Style Scoring:** Two-pass evaluation handles duplicate letters properly (`[G]`, `[Y]`, `[.]`).
- **Multi-Round Replay & Streaks:** Play consecutive rounds with automatic round count, win tally, and best streak tracking.
- **Input Validation:** Guards against wrong lengths, non-alphabetic entries, and unexpected EOF.
- **Zero External Dependencies:** Runs on standard Java 11+ (`javac` and `java`).

## Project Structure

```text
word-finder-cli/
├── .github/
│   └── workflows/
│       └── build.yml
├── src/
│   └── WordFinderGame.java
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 11 or higher**
- **Git**

### Clone, Compile, and Run

**Windows (PowerShell):**

```powershell
git clone [https://github.com/Tejasgiri29/word-finder-cli.git](https://github.com/Tejasgiri29/word-finder-cli.git)
cd word-finder-cli
javac -d out src\WordFinderGame.java
java -cp out WordFinderGame
```

**macOS / Linux (Bash):**

```bash
git clone [https://github.com/Tejasgiri29/word-finder-cli.git](https://github.com/Tejasgiri29/word-finder-cli.git)
cd word-finder-cli
javac -d out src/WordFinderGame.java
java -cp out WordFinderGame
```

## How to Play

- Enter a **5-letter alphabetic word** on each attempt (case-insensitive).
- Use the feedback tags after each guess:
  - `[G]` — Correct letter in the **right** position.
  - `[Y]` — Correct letter in the **wrong** position.
  - `[.]` — Letter is **not** in the hidden word.

## Example Gameplay

```text
=== WORD FINDER CLI ===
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
```