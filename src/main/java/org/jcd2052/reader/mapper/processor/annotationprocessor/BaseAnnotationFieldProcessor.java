package org.jcd2052.reader.mapper.processor.annotationprocessor;

import org.jcd2052.annotation.ExcelCell;
import org.jcd2052.reader.mapper.processor.IFieldProcessor;

import java.lang.reflect.Field;
import java.util.function.Predicate;

abstract class BaseAnnotationFieldProcessor implements IFieldProcessor {
    private static final Class<ExcelCell> EXCEL_CELL_CLASS = ExcelCell.class;

    @Override
    public Predicate<Field> getFilter() {
        return field -> field.isAnnotationPresent(EXCEL_CELL_CLASS);
    }

    protected ExcelCell getExcelCellAnnotation(Field field) {
        return field.getAnnotation(EXCEL_CELL_CLASS);
    }
}
