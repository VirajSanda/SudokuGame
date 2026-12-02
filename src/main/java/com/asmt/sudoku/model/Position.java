package com.asmt.sudoku.model;

public record Position(int row, int col) {

    public static Position parse(String text) {
        if (text == null || text.length() < 2) throw new IllegalArgumentException("Bad position: " + text);
        char rowChar = Character.toUpperCase(text.charAt(0));
        if (rowChar < 'A' || rowChar > 'I') throw new IllegalArgumentException("Bad row: " + text);
        int col;
        try { col = Integer.parseInt(text.substring(1)); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Bad column: " + text); }
        if (col < 1 || col > 9) throw new IllegalArgumentException("Bad column: " + text);
        return new Position(rowChar - 'A', col - 1);
    }

    public String label() { return (char)('A' + row) + String.valueOf(col + 1); }
}