package org.jcd2052.reader.mapper.processor.annotationprocess;

import org.apache.commons.lang3.StringUtils;
import org.jcd2052.annotation.ExcelCell;
import org.jcd2052.reader.exception.NoColumnWithIndexException;
import org.jcd2052.reader.exception.NoColumnWithNameException;
import org.jcd2052.reader.mapper.RawRowParser;
import org.jcd2052.reader.mapper.processor.IFieldProcess;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.function.Predicate;

@Component
public class ColumnNameAnnotationProcess extends BaseAnnotationFieldProcess implements IFieldProcess {
    @Override
    public Predicate<Field> getFilter() {
        return super.getFilter().and(field -> !getExcelCellAnnotation(field).columnName()
                .equals(StringUtils.EMPTY));
    }

    @Override
    public Function<Field, Object> getMapper(RawRowParser parser) {
        return field -> {
            ExcelCell excelCell = getExcelCellAnnotation(field);
            String excelCellColumnName = excelCell.columnName();
            int keyIndex = parser.getColumnIndex(excelCellColumnName);
            try {
                return parser.getParsedValueFromRow(keyIndex);
            } catch (NoColumnWithIndexException exception) {
                throw new NoColumnWithNameException("Table does not have a column with a name: " +
                        excelCellColumnName, exception);
            }
        };
    }
}
