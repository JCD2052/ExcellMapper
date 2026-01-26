package org.jcd2052.reader.mapper.processor.annotationprocessor;

import org.jcd2052.annotation.ExcelCell;
import org.jcd2052.reader.mapper.RawRowParser;

import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.function.Predicate;

public class IndexAnnotationFieldProcessor extends BaseAnnotationFieldProcessor {
    @Override
    public Predicate<Field> getFilter() {
        return super.getFilter().and(field -> getExcelCellAnnotation(field).columnIndex() >= 0);
    }

    @Override
    public Function<Field, Object> getMapper(RawRowParser parser) {
        return field -> {
            ExcelCell excelCell = getExcelCellAnnotation(field);
            int excelCellIndex = excelCell.columnIndex();
            return parser.getParsedValueFromRow(excelCellIndex);
        };
    }
}
