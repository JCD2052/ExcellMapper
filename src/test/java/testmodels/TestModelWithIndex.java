package testmodels;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jcd2052.annotation.ExcelCell;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TestModelWithIndex {
    @ExcelCell(columnIndex = 0)
    private int firstColumn;
    @ExcelCell(columnIndex = 1)
    private double secondColumn;
    private String columnNumberThree;
}
