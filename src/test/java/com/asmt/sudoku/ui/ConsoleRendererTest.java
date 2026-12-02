package com.asmt.sudoku.ui;

import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue; // Need this for the second test

class ConsoleRendererTest {

    private ConsoleRenderer renderer;

    @BeforeEach
    void setUp() {
        renderer = new ConsoleRenderer();
    }

    @Test
    void rendersEmptyGridWithHeader() {
        Grid grid = new Grid();

        String expected =
                "    1 2 3 4 5 6 7 8 9\n" +
                        "  A _ _ _ _ _ _ _ _ _\n" +
                        "  B _ _ _ _ _ _ _ _ _\n" +
                        "  C _ _ _ _ _ _ _ _ _\n" +
                        "  D _ _ _ _ _ _ _ _ _\n" +
                        "  E _ _ _ _ _ _ _ _ _\n" +
                        "  F _ _ _ _ _ _ _ _ _\n" +
                        "  G _ _ _ _ _ _ _ _ _\n" +
                        "  H _ _ _ _ _ _ _ _ _\n" +
                        "  I _ _ _ _ _ _ _ _ _\n";

        assertEquals(expected, renderer.render(grid));
    }

    @Test
    void rendersPreFilledAndUserNumbers() {
        Grid grid = new Grid();
        // Set up the top-left corner of the example puzzle.
        grid.setPreFilled(Position.parse("A1"), 5);
        grid.setPreFilled(Position.parse("A2"), 3);
        grid.set(Position.parse("A3"), 4); // User placed 4

        String rendered = renderer.render(grid);

        // We just check the first row to keep the test small
        assertTrue(rendered.contains("  A 5 3 4 _ _ _ _ _ _"));
    }
}