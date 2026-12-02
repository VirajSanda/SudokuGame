package com.asmt.sudoku.command;

import com.asmt.sudoku.model.Position;

public record PlaceNumberCommand(Position position, int value) implements Command {
}