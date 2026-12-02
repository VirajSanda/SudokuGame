# Sudoku Game

A command-line Sudoku game written in Java. It generates a puzzle with 30 pre-filled cells, accepts moves from the console, and checks the grid for row, column, and 3×3 subgrid violations.

## Features

- Randomly generated Sudoku puzzles
- Place or clear numbers in editable cells
- Request a hint for an empty cell
- Check the current grid for rule violations
- Quit or play a new puzzle
- Win detection using the generated solution
- JUnit 5 unit and integration tests

## Requirements

- Java 17 or newer
- Apache Maven 3.8 or newer
- Windows, Linux, or macOS

## Running the Game

From the project directory:

```bash
mvn compile exec:java
```

## Running Tests

```bash
mvn test
```

## Commands

| Command | Example | Description |
|---|---|---|
| Place a number | `A3 4` | Places 4 in row A, column 3 |
| Clear a cell | `C5 clear` | Clears editable cell C5 |
| Hint | `hint` | Reveals the correct value in an empty cell |
| Check | `check` | Checks for duplicate numbers |
| Quit | `quit` | Ends the current game |

Rows are labelled A through I and columns are labelled 1 through 9. Values must be between 1 and 9. Pre-filled cells cannot be changed or cleared.

## Project Structure

```text
src/main/java/com/asmt/sudoku/
├── Main.java                 Application entry point
├── SudokuGame.java           Game loop and command handling
├── command/                  Command classes and parser
├── model/                    Grid, cell, position, and move exceptions
├── puzzle/                   Puzzle generation and solution logic
├── ui/                       Console grid renderer
└── validation/               Sudoku rule validation

src/test/java/                JUnit tests
```

## Design Notes

The project separates command parsing, game state, rendering, puzzle generation, and validation into smaller classes. `SudokuGame` coordinates the console interaction, while `Grid` owns the cell values and pre-filled state. `DefaultValidator` checks rows, columns, and 3×3 subgrids, and `ConsoleRenderer` is responsible for formatting the grid.

The generator creates a valid solved grid, then leaves exactly 51 cells empty so that 30 pre-filled clues remain. Hints fill the first empty cell with the value from the generated solution.

## Example

```text
Welcome to Sudoku!

Here is your puzzle:
    1 2 3 4 5 6 7 8 9
  A 5 3 _ _ 7 _ _ _ _

Enter command (e.g., A3 4, C5 clear, hint, check, quit):
A3 4

Move accepted.
```
