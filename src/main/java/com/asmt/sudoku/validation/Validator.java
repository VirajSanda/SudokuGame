package com.asmt.sudoku.validation;

import com.asmt.sudoku.model.Grid;
import java.util.List;

public interface Validator {
    List<RuleViolation> validate(Grid grid);
}