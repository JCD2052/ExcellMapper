package testmodels;

import org.jcd2052.annotation.ExcelCell;


public class TestModelWithColumnName {
    @ExcelCell(columnName = "column1")
    private int firstColumn;
    @ExcelCell(columnName = "column2")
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
