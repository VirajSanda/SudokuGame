package com.asmt.sudoku.puzzle;

import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.Position;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PuzzleGenerator {

    public record Puzzle(Grid startGrid, int[][] solution) {}

    public Puzzle generate() {
        // 1. Generate a full, valid solved grid
        int[][] solvedGrid = generateSolvedGrid();

        // 2. Pick 51 random unique positions to be EMPTY
        List<Position> allPositions = new ArrayList<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                allPositions.add(new Position(r, c));
            }
        }
        Collections.shuffle(allPositions, new Random());

        boolean[][] isEmpty = new boolean[9][9];
        for (int i = 0; i < 51; i++) {
            Position p = allPositions.get(i);
            isEmpty[p.row()][p.col()] = true;
        }

        // 3. Construct the start grid using setPreFilled only for the 30 clues
        Grid startGrid = new Grid();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (!isEmpty[r][c]) {
                    startGrid.setPreFilled(new Position(r, c), solvedGrid[r][c]);
                }
            }
        }

        return new Puzzle(startGrid, solvedGrid);
    }

    private int[][] generateSolvedGrid() {
        int[][] grid = new int[9][9];
        fillGrid(grid);
        return grid;
    }

    private boolean fillGrid(int[][] grid) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 9; i++) numbers.add(i);
        Collections.shuffle(numbers);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (grid[r][c] == 0) {
                    for (int num : numbers) {
                        if (isValid(grid, r, c, num)) {
                            grid[r][c] = num;
                            if (fillGrid(grid)) return true;
                            grid[r][c] = 0; // backtrack
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(int[][] grid, int r, int c, int num) {
        for (int i = 0; i < 9; i++) {
            if (grid[r][i] == num || grid[i][c] == num) return false;
        }
        int startRow = (r / 3) * 3;
        int startCol = (c / 3) * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (grid[i][j] == num) return false;
            }
        }
        return true;
    }
}