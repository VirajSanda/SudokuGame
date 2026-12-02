package com.asmt.sudoku.validation;

import com.asmt.sudoku.model.Grid;
import com.asmt.sudoku.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {

    private Grid grid;
    private Validator validator;

    @BeforeEach
    void setUp() {
        grid = new Grid();
        validator = new DefaultValidator();

        // Set up a scenario based on the problem statement example:
        // Pre-fill A1 with 5, A2 with 3
        grid.setPreFilled(Position.parse("A1"), 5);
        grid.setPreFilled(Position.parse("A2"), 3);
    }

    @Test
    void detectsDuplicateInRow() {
        // Place 3 in A3 (Row A already has 3 in A2)
        grid.set(Position.parse("A3"), 3);

        List<RuleViolation> violations = validator.validate(grid);

        assertFalse(violations.isEmpty());
        assertEquals("Number 3 already exists in Row A.", violations.get(0).message());
    }

    @Test
    void detectsDuplicateInColumn() {
        // Place 5 in C1 (Column 1 already has 5 in A1)
        grid.set(Position.parse("C1"), 5);

        List<RuleViolation> violations = validator.validate(grid);

        assertFalse(violations.isEmpty());
        assertEquals("Number 5 already exists in Column 1.", violations.get(0).message());
    }

    @Test
    void detectsDuplicateInSubgrid() {
        // A1 is 5. Place 5 in B2 (same 3x3 subgrid as A1)
        grid.set(Position.parse("B2"), 5);

        List<RuleViolation> violations = validator.validate(grid);

        assertFalse(violations.isEmpty());
        assertEquals("Number 5 already exists in the same 3×3 subgrid.", violations.get(0).message());
    }

    @Test
    void allowsValidMove() {
        // Place 4 in A3 (No 4 in Row A, Col 3, or top-left subgrid)
        grid.set(Position.parse("A3"), 4);

        List<RuleViolation> violations = validator.validate(grid);

        assertTrue(violations.isEmpty());
    }
}
