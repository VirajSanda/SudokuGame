package com.asmt.sudoku;

import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.Position;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SudokuGameTest {

    @Test
    void prefilledMoveIsRejected() {
        // Setup puzzle: A1 is pre-filled with 5
        Grid grid = new Grid();
        grid.setPreFilled(Position.parse("A1"), 5);

        // Simulate user typing: "A1 6" (invalid), then "quit"
        String input = "A1 6\nquit\n";

        // Capture the console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outContent);

        SudokuGame game = new SudokuGame(
                new ByteArrayInputStream(input.getBytes()),
                out,
                grid,
                new int[9][9]
        );

        game.run();

        String output = outContent.toString();
        assertTrue(output.contains("Invalid move. A1 is pre-filled."));
        assertTrue(output.contains("Here is your puzzle:"));
    }

    @Test
    void hintRevealsFirstEmptyCellUsingSolution() {
        Grid grid = new Grid();
        int[][] solution = new int[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                solution[r][c] = (r * 3 + r / 3 + c) % 9 + 1;
            }
        }

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        SudokuGame game = new SudokuGame(
                new ByteArrayInputStream("hint\nquit\n".getBytes()),
                new PrintStream(outContent),
                grid,
                solution
        );

        game.run();

        assertTrue(outContent.toString().contains("Hint: Cell A1 = " + solution[0][0]));
        assertEquals(solution[0][0], grid.get(Position.parse("A1")));
    }

    @Test
    void completesGameWhenGridIsFullAndValid() {
        // Create a completely empty grid
        Grid grid = new Grid();

        // Create a fully solved 9x9 solution
        int[][] solution = new int[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                // Simple valid solved grid formula
                solution[r][c] = (r * 3 + r / 3 + c) % 9 + 1;
            }
        }

        // Fill all but A1, so this test only checks the final move.
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (r == 0 && c == 0) continue;
                grid.setPreFilled(new Position(r, c), solution[r][c]);
            }
        }

        // The user places the final number at A1
        String input = "A1 " + solution[0][0] + "\n";

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outContent);

        SudokuGame game = new SudokuGame(
                new ByteArrayInputStream(input.getBytes()),
                out,
                grid,
                solution
        );

        game.run();

        String output = outContent.toString();
        assertTrue(output.contains("You have successfully completed the Sudoku puzzle!"));
    }
}