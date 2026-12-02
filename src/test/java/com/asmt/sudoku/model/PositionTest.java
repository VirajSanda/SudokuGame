package com.asmt.sudoku.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test void parsesA3AsZeroIndexed() {
        Position p = Position.parse("A3");
        assertEquals(0, p.row());
        assertEquals(2, p.col());
    }

    @Test void parsesI9() {
        Position p = Position.parse("I9");
        assertEquals(8, p.row());
        assertEquals(8, p.col());
    }

    @Test void isCaseInsensitiveOnRow() {
        assertEquals(Position.parse("A1"), Position.parse("a1"));
    }

    @Test void rejectsOutOfRangeColumn() {
        assertThrows(IllegalArgumentException.class, () -> Position.parse("A10"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse("A0"));
    }

    @Test void rejectsOutOfRangeRow() {
        assertThrows(IllegalArgumentException.class, () -> Position.parse("J1"));
    }

    @Test void rejectsGarbage() {
        assertThrows(IllegalArgumentException.class, () -> Position.parse(""));
        assertThrows(IllegalArgumentException.class, () -> Position.parse("A"));
        assertThrows(IllegalArgumentException.class, () -> Position.parse("33"));
    }
}