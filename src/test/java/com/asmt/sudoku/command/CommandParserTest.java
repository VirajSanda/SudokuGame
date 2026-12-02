package com.asmt.sudoku.command;

import com.asmt.sudoku.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandParserTest {

    private CommandParser parser;

    @BeforeEach
    void setUp() {
        parser = new CommandParser();
    }

    @Test
    void parsesPlaceNumberCommand() {
        // "A3 4" means Place 4 at A3
        Command cmd = parser.parse("A3 4");
        assertInstanceOf(PlaceNumberCommand.class, cmd);
        PlaceNumberCommand placeCmd = (PlaceNumberCommand) cmd;
        assertEquals(Position.parse("A3"), placeCmd.position());
        assertEquals(4, placeCmd.value());
    }

    @Test
    void parsesClearCommand() {
        Command cmd = parser.parse("C5 clear");
        assertInstanceOf(ClearCellCommand.class, cmd);
        ClearCellCommand clearCmd = (ClearCellCommand) cmd;
        assertEquals(Position.parse("C5"), clearCmd.position());
    }

    @Test
    void parsesHintCommand() {
        Command cmd = parser.parse("hint");
        assertInstanceOf(HintCommand.class, cmd);
    }

    @Test
    void parsesCheckCommand() {
        Command cmd = parser.parse("check");
        assertInstanceOf(CheckCommand.class, cmd);
    }

    @Test
    void parsesQuitCommand() {
        Command cmd = parser.parse("quit");
        assertInstanceOf(QuitCommand.class, cmd);
    }

    @Test
    void rejectsInvalidCommands() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse("A3 10")); // number out of bounds
        assertThrows(IllegalArgumentException.class, () -> parser.parse("hello")); // gibberish
        assertThrows(IllegalArgumentException.class, () -> parser.parse("")); // empty
    }
}