package com.asmt.sudoku.command;

import com.asmt.sudoku.model.Position;

public class CommandParser {

    public Command parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Command cannot be empty.");
        }

        String trimmed = input.trim().toLowerCase();

        // Handle simple one-word commands
        if (trimmed.equals("hint")) return new HintCommand();
        if (trimmed.equals("check")) return new CheckCommand();
        if (trimmed.equals("quit")) return new QuitCommand();

        // Handle "C5 clear"
        if (trimmed.endsWith(" clear")) {
            String posStr = trimmed.replace(" clear", "").trim();
            Position pos = Position.parse(posStr); // Reuse our tested Position parser!
            return new ClearCellCommand(pos);
        }

        // Handle "A3 4"
        String[] parts = trimmed.split("\\s+"); // split by whitespace
        if (parts.length == 2) {
            try {
                Position pos = Position.parse(parts[0]);
                int value = Integer.parseInt(parts[1]);

                if (value < 1 || value > 9) {
                    throw new IllegalArgumentException("Number must be between 1 and 9.");
                }
                return new PlaceNumberCommand(pos, value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number format.");
            }
        }

        throw new IllegalArgumentException("Unknown command: " + input);
    }
}