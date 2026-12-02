package com.asmt.sudoku;

import com.asmt.sudoku.command.*;
import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.IllegalMoveException;
import com.asmt.sudoku.model.Position;
import com.asmt.sudoku.ui.ConsoleRenderer;
import com.asmt.sudoku.validation.DefaultValidator;
import com.asmt.sudoku.validation.RuleViolation;
import com.asmt.sudoku.validation.Validator;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;

public class SudokuGame {
    private final Scanner scanner;
    private final PrintStream out;
    private final Grid grid;
    private final ConsoleRenderer renderer;
    private final CommandParser parser;
    private final Validator validator;
    private final int[][] solution;
    private boolean isRunning;

    public SudokuGame(InputStream in, PrintStream out, Grid grid, int[][] solution) {
        this.scanner = new Scanner(in);
        this.out = out;
        this.grid = grid;
        this.solution = solution;
        this.renderer = new ConsoleRenderer();
        this.parser = new CommandParser();
        this.validator = new DefaultValidator();
        this.isRunning = true;
    }

    public void run() {
        out.println("Welcome to Sudoku!\n");
        out.println("Here is your puzzle:");
        out.println(renderer.render(grid));

        while (isRunning) {
            out.println("Enter command (e.g., A3 4, C5 clear, hint, check, quit):");
            String input = scanner.nextLine();

            try {
                Command cmd = parser.parse(input);
                execute(cmd);
            } catch (IllegalArgumentException e) {
                out.println("\n" + e.getMessage() + "\n");
            }
        }
    }

    private void execute(Command cmd) {
        if (cmd instanceof PlaceNumberCommand p) {
            handlePlace(p);
        } else if (cmd instanceof ClearCellCommand c) {
            handleClear(c);
        } else if (cmd instanceof CheckCommand) {
            handleCheck();
        } else if (cmd instanceof HintCommand) {
            giveHint();
        } else if (cmd instanceof QuitCommand) {
            out.println("\nGoodbye!");
            isRunning = false;
        }
    }

    private void handlePlace(PlaceNumberCommand cmd) {
        try {
            grid.set(cmd.position(), cmd.value());
            out.println("\nMove accepted.\n");
            out.println("Current grid:");
            out.println(renderer.render(grid));
            checkForWin();
        } catch (IllegalMoveException e) {
            out.println("\nInvalid move. " + e.getMessage() + "\n");
            out.println("Current grid:");
            out.println(renderer.render(grid));
        }
    }

    private void handleClear(ClearCellCommand cmd) {
        try {
            grid.clear(cmd.position());
            out.println("\nCell cleared.\n");
            out.println("Current grid:");
            out.println(renderer.render(grid));
        } catch (IllegalMoveException e) {
            out.println("\nInvalid move. " + e.getMessage() + "\n");
            out.println("Current grid:");
            out.println(renderer.render(grid));
        }
    }

    private void handleCheck() {
        List<RuleViolation> violations = validator.validate(grid);
        if (violations.isEmpty()) {
            out.println("\nNo rule violations detected.\n");
        } else {
            // Print the first violation as per the spec
            out.println("\n" + violations.get(0).message() + "\n");
        }
    }

    private void checkForWin() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Position pos = new Position(r, c);
                if (grid.get(pos) == 0 || grid.get(pos) != solution[r][c]) {
                    return;
                }
            }
        }

        if (validator.validate(grid).isEmpty()) {
            out.println("\nYou have successfully completed the Sudoku puzzle!");
            out.println("Press any key to play again...");
            isRunning = false;
        }
    }

    private void giveHint() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Position pos = new Position(r, c);
                if (grid.get(pos) == 0) {
                    grid.set(pos, solution[r][c]);
                    out.println("\nHint: Cell " + pos.label() + " = " + solution[r][c]);
                    out.println("Current grid:");
                    out.println(renderer.render(grid));
                    checkForWin();
                    return;
                }
            }
        }

        out.println("\nNo hints available, the puzzle is either solved or no hints can be given.");
    }
}