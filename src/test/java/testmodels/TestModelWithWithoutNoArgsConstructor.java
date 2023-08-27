package testmodels;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.jcd2052.annotation.ExcelCell;

@AllArgsConstructor
@Data
public class TestModelWithWithoutNoArgsConstructor {
    @ExcelCell(columnIndex = 0)
    private int firstColumn;
    @ExcelCell(columnIndex = 1)
    private double secondColumn;
    private String columnNumberThree;
}
