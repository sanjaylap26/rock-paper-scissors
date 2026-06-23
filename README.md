# 🪨📄✂️ Rock-Paper-Scissors — Java Console Game

A beginner-friendly Rock-Paper-Scissors game written in a **single Java file**.
No packages, no external libraries — just one `Main.java` and you're ready to play.

---

## 📋 Features

- 🎮 Personalised welcome using the player's name
- 🎲 Random computer choice generated each round
- ✅ Input validation — handles letters, blanks, and out-of-range numbers
- 📊 Live scoreboard updated after every round (Wins / Losses / Draws)
- 🏆 Final scoreboard with overall verdict on exit
- 🖥️ Clean, emoji-enhanced console formatting

---

## 🛠️ Technologies Used

| Tool | Purpose |
|---|---|
| Java 11+ | Language & runtime |
| `java.util.Scanner` | Reading keyboard input |
| `java.util.Random` | Generating the computer's move |

No external dependencies or build tools required.

---

## ▶️ How to Run

### Prerequisites
- Java 11 or higher installed (`java -version` to check)

### Steps

```bash
# 1. Compile
javac Main.java

# 2. Run
java Main
```

That's it — two commands, one file.

---

## 🖥️ Sample Output

```
  ╔══════════════════════════════════════╗
  ║   🪨  ROCK  📄  PAPER  ✂️  SCISSORS   ║
  ║       Console Game — Java 11+        ║
  ╚══════════════════════════════════════╝

  Enter your name: Alice

  Welcome, Alice! Let's play! 🎮

  ┌───────────────────────┐
  │      YOUR MOVE        │
  ├───────────────────────┤
  │  [1]  🪨  Rock        │
  │  [2]  📄  Paper       │
  │  [3]  ✂️   Scissors   │
  │  [4]  🚪  Exit        │
  └───────────────────────┘
  Choose (1-4): 1

  ─────────────────────────────────────
  Round 1
  ─────────────────────────────────────
  Alice      →  🪨 Rock
  Computer   →  ✂️ Scissors

  ✅  Alice wins this round!

  ─────────────────────────────────────
  SCORE  |  Alice: 1   Computer: 0   Draws: 0
  ─────────────────────────────────────

  [ ... more rounds ... ]

  You chose to exit.

  ╔══════════════════════════════════════╗
  ║          FINAL  SCOREBOARD           ║
  ╠══════════════════════════════════════╣
  ║  Alice                Wins:  3       ║
  ║  Computer             Wins:  1       ║
  ║  Draws                        1      ║
  ║  Total rounds                 5      ║
  ╠══════════════════════════════════════╣
  ║  🏆  Alice wins overall!             ║
  ╚══════════════════════════════════════╝

  Thanks for playing! See you next time! 👋
```

---

## 🧩 Methods Explained

| Method | Description |
|---|---|
| `main()` | Entry point; owns the game loop |
| `displayMenu()` | Prints the numbered move options |
| `getComputerChoice()` | Returns a random int (1, 2, or 3) |
| `determineWinner()` | Compares picks; returns `"WIN"`, `"LOSE"`, or `"DRAW"` |
| `displayScoreboard()` | Prints the live score after each round |
| `announceResult()` | Displays the round outcome and updates counters |
| `getMenuChoice()` | Validates and returns a menu selection |
| `getPlayerName()` | Gets a non-blank name from the user |
| `displayFinalScoreboard()` | Shown once on exit with overall verdict |
| `printBanner()` | ASCII art header at startup |
| `toEmoji()` | Maps choice numbers to display emojis |

---

## 💡 Java Concepts Used

- **`static` variables** — `playerScore`, `computerScore`, `drawCount`, and `roundNumber` are declared `static` so every method in the class can read and update them without passing them as parameters.
- **`static` methods** — All methods are `static` because there is only one class and no objects are created.
- **`Scanner`** — Wraps `System.in` to read lines the user types.
- **`Random.nextInt(3) + 1`** — Produces a uniform random integer in [1, 3].
- **`try / catch (NumberFormatException)`** — Catches non-numeric input so the program doesn't crash.
- **`switch` statement** — Clean branching on the result string and on menu choices.
- **`String.repeat()`** — Used in the final scoreboard to pad spacing (Java 11+).
- **`while (true)` loop with `boolean` flag** — Keeps the game running until the player chooses to exit.

---

## 🚀 Future Enhancements

- [ ] Best-of-3 or Best-of-5 tournament mode
- [ ] Difficulty levels (computer makes smarter choices)
- [ ] High-score saved to a `.txt` file between sessions
- [ ] Colour output using ANSI escape codes
- [ ] Unit tests with JUnit 5

---

## 📄 License

MIT — free to use, modify, and include in your portfolio.
