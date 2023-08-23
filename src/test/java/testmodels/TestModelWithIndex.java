package testmodels;

import org.jcd2052.annotation.ExcelCell;

public class TestModelWithIndex {
    @ExcelCell(columnIndex = 0)
    private int firstColumn;
    @ExcelCell(columnIndex = 1)
    private double secondColumn;
    private String columnNumberThree;

    @Override
    public String toString() {
        return "TestModel{" +
                "firstColumn=" + firstColumn +
                ", secondColumn=" + secondColumn +
                ", thirdColumn='" + columnNumberThree + '\'' +
                '}';
    }
}
