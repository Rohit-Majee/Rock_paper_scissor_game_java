package com.game;

import java.util.Random;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("======================================");
        System.out.println("   ROCK  PAPER  SCISSORS");
        System.out.println("        Best of 5 Game");
        System.out.println("======================================");

        boolean playAgain = true;

        while (playAgain) {

            int userScore = 0;
            int computerScore = 0;
            int round = 1;

            while (round <= 5) {

                System.out.println("\nRound " + round);
                System.out.print("Enter your choice (rock/paper/scissors): ");
                String userChoice = sc.nextLine().toLowerCase();

                if (!isValidChoice(userChoice)) {
                    System.out.println("Invalid choice! Try again.");
                    continue;
                }

                String computerChoice = getComputerChoice(random);
                System.out.println("Computer chose: " + computerChoice);

                int result = decideWinner(userChoice, computerChoice);

                if (result == 1) {
                    System.out.println("You win this round!");
                    userScore++;
                } else if (result == -1) {
                    System.out.println("Computer wins this round!");
                    computerScore++;
                } else {
                    System.out.println("This round is a draw!");
                }

                round++;
            }

            System.out.println("\n========== FINAL SCORE ==========");
            System.out.println("You: " + userScore);
            System.out.println("Computer: " + computerScore);

            if (userScore > computerScore) {
                System.out.println("You won the game!");
            } else if (computerScore > userScore) {
                System.out.println("Computer won the game!");
            } else {
                System.out.println("It's a tie game!");
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = sc.nextLine().toLowerCase();
            playAgain = response.equals("yes");
        }

        System.out.println("\nThanks for playing!");
        sc.close();
    }

    private static boolean isValidChoice(String choice) {
        return choice.equals("rock") || choice.equals("paper") || choice.equals("scissors");
    }

    private static String getComputerChoice(Random random) {
        String[] choices = {"rock", "paper", "scissors"};
        return choices[random.nextInt(3)];
    }

    private static int decideWinner(String user, String computer) {
        if (user.equals(computer)) return 0;

        if ((user.equals("rock") && computer.equals("scissors")) ||
            (user.equals("paper") && computer.equals("rock")) ||
            (user.equals("scissors") && computer.equals("paper"))) {
            return 1;
        }

        return -1;
    }
}
