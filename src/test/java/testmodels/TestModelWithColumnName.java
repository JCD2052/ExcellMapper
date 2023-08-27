package testmodels;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jcd2052.annotation.ExcelCell;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TestModelWithColumnName {
    @ExcelCell(columnName = "column1")
    private int firstColumn;
    @ExcelCell(columnName = "column2")
    private double secondColumn;
    private String columnNumberThree;
}
