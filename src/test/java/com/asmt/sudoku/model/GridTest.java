package com.asmt.sudoku.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GridTest {

    private Grid grid;

    @BeforeEach
    void setUp() {
        // Set up an empty grid, but pre-fill cell A1 (row 0, col 0) with 5
        grid = new Grid();
        grid.setPreFilled(new Position(0, 0), 5);
    }

    @Test
    void canSetEmptyCell() {
        Position a3 = Position.parse("A3"); // row 0, col 2
        grid.set(a3, 4);
        assertEquals(4, grid.get(a3));
    }

    @Test
    void cannotModifyPreFilledCell() {
        Position a1 = Position.parse("A1");
        // Trying to set A1 (which is pre-filled with 5) to a new number
        assertThrows(IllegalMoveException.class, () -> grid.set(a1, 7));
    }

    @Test
    void cannotClearPreFilledCell() {
        Position a1 = Position.parse("A1");
        assertThrows(IllegalMoveException.class, () -> grid.clear(a1));
    }

    @Test
    void canClearEmptyCell() {
        Position a3 = Position.parse("A3");
        grid.set(a3, 4);
        grid.clear(a3);
        assertEquals(0, grid.get(a3)); // 0 means empty
    }
}
