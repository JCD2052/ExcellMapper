package org.jcd2052.model;

import org.jcd2052.annotation.ExcelCell;

public class TestModel {
    @ExcelCell(index = 1)
    private int firstColumn;
    @ExcelCell(columnName = "column2")
    private double secondColumn;
    private String thirdColumn;

    @Override
    public String toString() {
        return "TestModel{" +
                "firstColumn=" + firstColumn +
                ", secondColumn=" + secondColumn +
                ", thirdColumn='" + thirdColumn + '\'' +
                '}';
    }
}
