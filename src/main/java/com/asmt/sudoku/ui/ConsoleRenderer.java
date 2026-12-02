package com.asmt.sudoku.ui;

import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.Position;

public class ConsoleRenderer {

    public String render(Grid grid) {
        StringBuilder sb = new StringBuilder();

        // Header
        sb.append("    1 2 3 4 5 6 7 8 9\n");

        // Rows
        for (int r = 0; r < 9; r++) {
            char rowLetter = (char) ('A' + r);
            sb.append("  ").append(rowLetter).append(" ");

            for (int c = 0; c < 9; c++) {
                int val = grid.get(new Position(r, c));
                if (val == 0) {
                    sb.append("_ ");
                } else {
                    sb.append(val).append(" ");
                }
            }
            // Remove the last space and add a newline
            sb.setLength(sb.length() - 1);
            sb.append("\n");
        }

        return sb.toString();
    }
}