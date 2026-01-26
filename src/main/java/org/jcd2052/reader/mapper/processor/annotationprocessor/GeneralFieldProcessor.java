package org.jcd2052.reader.mapper.processor.annotationprocessor;

import org.apache.commons.lang3.reflect.FieldUtils;
import org.jcd2052.reader.mapper.RawRowParser;
import org.jcd2052.reader.mapper.processor.IFieldProcessor;

import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.function.Predicate;

public class GeneralFieldProcessor implements IFieldProcessor {
    @Override
    public Predicate<Field> getFilter() {
        return field -> field.getDeclaredAnnotations().length == 0;
    }

    @Override
    public Function<Field, Object> getMapper(RawRowParser parser) {
        return field -> {
            int fieldIndex = parser.getColumnIndex(field.getName());
            int keyIndex = fieldIndex != -1 ? fieldIndex : FieldUtils.getAllFieldsList(field.getDeclaringClass())
                    .indexOf(field);
            return parser.getParsedValueFromRow(keyIndex);
        };
    }
}
