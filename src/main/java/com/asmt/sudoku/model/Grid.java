package com.asmt.sudoku.model;

public class Grid {
    private final Cell[][] cells = new Cell[9][9];

    public Grid() {
        // Initialize all cells to empty (0) and not pre-filled
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                cells[r][c] = new Cell(0, false);
            }
        }
    }

    // Used during setup to lock in the starting puzzle numbers
    public void setPreFilled(Position pos, int value) {
        if (value < 1 || value > 9) {
            throw new IllegalArgumentException("Number must be between 1 and 9.");
        }
        cells[pos.row()][pos.col()] = new Cell(value, true);
    }

    public int get(Position pos) {
        return cells[pos.row()][pos.col()].getValue();
    }

    public void set(Position pos, int value) {
        if (value < 0 || value > 9) {
            throw new IllegalMoveException("Number must be between 1 and 9.");
        }

        Cell cell = cells[pos.row()][pos.col()];
        if (cell.isPreFilled()) {
            throw new IllegalMoveException(pos.label() + " is pre-filled.");
        }
        cell.setValue(value);
    }

    public void clear(Position pos) {
        Cell cell = cells[pos.row()][pos.col()];
        if (cell.isPreFilled()) {
            throw new IllegalMoveException(pos.label() + " is pre-filled.");
        }
        cell.setValue(0);
    }
}