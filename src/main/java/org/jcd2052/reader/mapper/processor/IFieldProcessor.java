package org.jcd2052.reader.mapper.processor;

import org.jcd2052.reader.mapper.RawRowParser;

import java.lang.reflect.Field;
import java.util.function.Function;
import java.util.function.Predicate;

public interface IFieldProcessor {
    Predicate<Field> getFilter();

    Function<Field, Object> getMapper(RawRowParser parser);
}
