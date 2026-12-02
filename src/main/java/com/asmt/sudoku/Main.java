package com.asmt.sudoku;

import com.asmt.sudoku.puzzle.PuzzleGenerator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            PuzzleGenerator generator = new PuzzleGenerator();
            PuzzleGenerator.Puzzle puzzle = generator.generate();

            SudokuGame game = new SudokuGame(
                    System.in,
                    System.out,
                    puzzle.startGrid(),
                    puzzle.solution()
            );

            game.run(); // This blocks until the game is won or quit

            System.out.println("\nPress Enter to play again, or type 'n' to exit...");
            String input = scanner.nextLine();
            if (input.trim().equalsIgnoreCase("n")) {
                playAgain = false;
            }
        }
        System.out.println("Thanks for playing!");
    }
}