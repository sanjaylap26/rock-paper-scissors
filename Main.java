import java.util.Scanner;
import java.util.Random;

/**
 * ============================================================
 *  Rock-Paper-Scissors — Single File Console Game
 *  Author : [Your Name]
 *  Version: 1.0
 *  Java   : 11+
 *
 *  How to compile & run:
 *    javac Main.java
 *    java  Main
 * ============================================================
 */
public class Main {

    // ── Shared objects (accessible by all methods) ──────────
    static Scanner scanner = new Scanner(System.in);
    static Random  random  = new Random();

    // ── Score trackers ──────────────────────────────────────
    static int playerScore   = 0;
    static int computerScore = 0;
    static int drawCount     = 0;
    static int roundNumber   = 0;

    // ── Choice labels (index 1-3 map to the menu options) ───
    static String[] choices = { "", "Rock", "Paper", "Scissors" };

    // ============================================================
    //  ENTRY POINT
    // ============================================================
    public static void main(String[] args) {

        // Welcome banner
        printBanner();

        // Get player name with validation
        String playerName = getPlayerName();
        System.out.println("\n  Welcome, " + playerName + "! Let's play! 🎮\n");

        // Game loop — keeps running until the user picks Exit
        boolean playing = true;
        while (playing) {

            displayMenu();
            int choice = getMenuChoice();

            if (choice == 4) {
                // User chose to exit
                playing = false;

            } else {
                // Valid move chosen — play a round
                roundNumber++;
                int computerChoice = getComputerChoice();

                // Show what each side picked
                System.out.println("\n  ─────────────────────────────────────");
                System.out.println("  Round " + roundNumber);
                System.out.println("  ─────────────────────────────────────");
                System.out.println("  " + playerName + "  →  "
                        + toEmoji(choice)   + " " + choices[choice]);
                System.out.println("  Computer   →  "
                        + toEmoji(computerChoice) + " " + choices[computerChoice]);
                System.out.println();

                // Determine & announce the winner, then update scores
                String result = determineWinner(choice, computerChoice);
                announceResult(result, playerName);
                displayScoreboard(playerName);
            }
        }

        // Final scoreboard before exiting
        System.out.println("\n  You chose to exit.");
        displayFinalScoreboard(playerName);

        scanner.close();
    }

    // ============================================================
    //  METHOD: displayMenu()
    //  Shows the four numbered options to the player.
    // ============================================================
    static void displayMenu() {
        System.out.println("  ┌───────────────────────┐");
        System.out.println("  │      YOUR MOVE        │");
        System.out.println("  ├───────────────────────┤");
        System.out.println("  │  [1]  🪨  Rock        │");
        System.out.println("  │  [2]  📄  Paper       │");
        System.out.println("  │  [3]  ✂️   Scissors   │");
        System.out.println("  │  [4]  🚪  Exit        │");
        System.out.println("  └───────────────────────┘");
        System.out.print("  Choose (1-4): ");
    }

    // ============================================================
    //  METHOD: getComputerChoice()
    //  Uses Random to pick 1, 2, or 3 for the computer.
    //  Returns an int: 1 = Rock, 2 = Paper, 3 = Scissors.
    // ============================================================
    static int getComputerChoice() {
        return random.nextInt(3) + 1;   // nextInt(3) gives 0,1,2 → +1 = 1,2,3
    }

    // ============================================================
    //  METHOD: determineWinner(int playerChoice, int computerChoice)
    //  Compares the two choices and returns:
    //    "WIN"  — player wins
    //    "LOSE" — computer wins
    //    "DRAW" — both picked the same
    // ============================================================
    static String determineWinner(int playerChoice, int computerChoice) {

        if (playerChoice == computerChoice) {
            return "DRAW";
        }

        // All combinations where the player wins
        boolean playerWins =
            (playerChoice == 1 && computerChoice == 3) ||  // Rock beats Scissors
            (playerChoice == 2 && computerChoice == 1) ||  // Paper beats Rock
            (playerChoice == 3 && computerChoice == 2);    // Scissors beats Paper

        return playerWins ? "WIN" : "LOSE";
    }

    // ============================================================
    //  METHOD: displayScoreboard(String playerName)
    //  Prints the running score after every round.
    // ============================================================
    static void displayScoreboard(String playerName) {
        System.out.println("  ─────────────────────────────────────");
        System.out.printf ("  SCORE  |  %s: %d   Computer: %d   Draws: %d%n",
                playerName, playerScore, computerScore, drawCount);
        System.out.println("  ─────────────────────────────────────\n");
    }

    // ============================================================
    //  HELPER: getMenuChoice()
    //  Reads input and validates it is 1, 2, 3, or 4.
    //  Keeps asking until the user enters a valid number.
    // ============================================================
    static int getMenuChoice() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= 1 && value <= 4) {
                    return value;
                }
                System.out.print("  ⚠  Please enter 1, 2, 3, or 4: ");
            } catch (NumberFormatException e) {
                // User typed letters — not a number
                System.out.print("  ⚠  Invalid input. Enter 1, 2, 3, or 4: ");
            }
        }
    }

    // ============================================================
    //  HELPER: announceResult(String result, String playerName)
    //  Prints the round outcome and updates the score counters.
    // ============================================================
    static void announceResult(String result, String playerName) {
        switch (result) {
            case "WIN":
                System.out.println("  ✅  " + playerName + " wins this round!");
                playerScore++;
                break;
            case "LOSE":
                System.out.println("  ❌  Computer wins this round!");
                computerScore++;
                break;
            case "DRAW":
                System.out.println("  🤝  It's a draw!");
                drawCount++;
                break;
        }
        System.out.println();
    }

    // ============================================================
    //  HELPER: getPlayerName()
    //  Prompts for a name and re-prompts if the input is blank.
    // ============================================================
    static String getPlayerName() {
        String name = "";
        while (name.isEmpty()) {
            System.out.print("  Enter your name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("  ⚠  Name cannot be blank. Try again.");
            }
        }
        return name;
    }

    // ============================================================
    //  HELPER: displayFinalScoreboard(String playerName)
    //  Shown once when the player exits the game.
    // ============================================================
    static void displayFinalScoreboard(String playerName) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║          FINAL  SCOREBOARD           ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.printf ("  ║  %-14s       Wins: %2d         ║%n", playerName, playerScore);
        System.out.printf ("  ║  %-14s       Wins: %2d         ║%n", "Computer", computerScore);
        System.out.printf ("  ║  Draws                    %2d         ║%n", drawCount);
        System.out.printf ("  ║  Total rounds             %2d         ║%n", roundNumber);
        System.out.println("  ╠══════════════════════════════════════╣");

        // Overall verdict
        if (roundNumber == 0) {
            System.out.println("  ║  No rounds played.                   ║");
        } else if (playerScore > computerScore) {
            System.out.printf("  ║  🏆  %s wins overall!%s║%n",
                    playerName, " ".repeat(Math.max(1, 32 - playerName.length())));
        } else if (computerScore > playerScore) {
            System.out.println("  ║  💻  Computer wins overall!          ║");
        } else {
            System.out.println("  ║  🤝  Overall result: It's a tie!     ║");
        }

        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("\n  Thanks for playing! See you next time! 👋\n");
    }

    // ============================================================
    //  HELPER: printBanner()
    //  ASCII art welcome header shown at startup.
    // ============================================================
    static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║   🪨  ROCK  📄  PAPER  ✂️  SCISSORS   ║");
        System.out.println("  ║       Console Game — Java 11+        ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println();
    }

    // ============================================================
    //  HELPER: toEmoji(int choice)
    //  Maps 1/2/3 to the matching emoji for display.
    // ============================================================
    static String toEmoji(int choice) {
        switch (choice) {
            case 1:  return "🪨";
            case 2:  return "📄";
            case 3:  return "✂️";
            default: return "❓";
        }
    }
}
