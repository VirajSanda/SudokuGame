package com.asmt.sudoku.validation;

import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.Position;

import java.util.ArrayList;
import java.util.List;

public class DefaultValidator implements Validator {

    @Override
    public List<RuleViolation> validate(Grid grid) {
        List<RuleViolation> violations = new ArrayList<>();

        // 1. Check Rows
        for (int r = 0; r < 9; r++) {
            if (hasDuplicateInRow(grid, r)) {
                // Find the specific duplicate number to put in the message
                int dupNum = findDuplicate(grid, true, r, -1);
                char rowLetter = (char) ('A' + r);
                violations.add(new RuleViolation("Number " + dupNum + " already exists in Row " + rowLetter + "."));
                return violations; // Return first violation just like the spec
            }
        }

        // 2. Check Columns
        for (int c = 0; c < 9; c++) {
            if (hasDuplicateInCol(grid, c)) {
                int dupNum = findDuplicate(grid, false, -1, c);
                violations.add(new RuleViolation("Number " + dupNum + " already exists in Column " + (c + 1) + "."));
                return violations;
            }
        }

        // 3. Check 3x3 Subgrids
        for (int blockRow = 0; blockRow < 3; blockRow++) {
            for (int blockCol = 0; blockCol < 3; blockCol++) {
                if (hasDuplicateInSubgrid(grid, blockRow, blockCol)) {
                    int dupNum = findSubgridDuplicate(grid, blockRow, blockCol);
                    violations.add(new RuleViolation("Number " + dupNum + " already exists in the same 3×3 subgrid."));
                    return violations;
                }
            }
        }

        return violations; // Empty list means no violations!
    }

    // --- Helper Methods ---

    private boolean hasDuplicateInRow(Grid grid, int row) {
        boolean[] seen = new boolean[10]; // 1-9
        for (int c = 0; c < 9; c++) {
            int val = grid.get(new Position(row, c));
            if (val != 0) {
                if (seen[val]) return true;
                seen[val] = true;
            }
        }
        return false;
    }

    private boolean hasDuplicateInCol(Grid grid, int col) {
        boolean[] seen = new boolean[10];
        for (int r = 0; r < 9; r++) {
            int val = grid.get(new Position(r, col));
            if (val != 0) {
                if (seen[val]) return true;
                seen[val] = true;
            }
        }
        return false;
    }

    private boolean hasDuplicateInSubgrid(Grid grid, int blockRow, int blockCol) {
        boolean[] seen = new boolean[10];
        int startRow = blockRow * 3;
        int startCol = blockCol * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                int val = grid.get(new Position(r, c));
                if (val != 0) {
                    if (seen[val]) return true;
                    seen[val] = true;
                }
            }
        }
        return false;
    }

    private int findDuplicate(Grid grid, boolean isRow, int row, int col) {
        boolean[] seen = new boolean[10];
        if (isRow) {
            for (int c = 0; c < 9; c++) {
                int val = grid.get(new Position(row, c));
                if (val != 0 && seen[val]) return val;
                if (val != 0) seen[val] = true;
            }
        } else {
            for (int r = 0; r < 9; r++) {
                int val = grid.get(new Position(r, col));
                if (val != 0 && seen[val]) return val;
                if (val != 0) seen[val] = true;
            }
        }
        return -1;
    }

    private int findSubgridDuplicate(Grid grid, int blockRow, int blockCol) {
        boolean[] seen = new boolean[10];
        int startRow = blockRow * 3;
        int startCol = blockCol * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                int val = grid.get(new Position(r, c));
                if (val != 0 && seen[val]) return val;
                if (val != 0) seen[val] = true;
            }
        }
        return -1;
    }
}