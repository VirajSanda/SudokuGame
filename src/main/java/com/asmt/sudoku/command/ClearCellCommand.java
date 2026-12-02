package com.asmt.sudoku.command;

import com.asmt.sudoku.model.Position;

public record ClearCellCommand(Position position) implements Command {
}