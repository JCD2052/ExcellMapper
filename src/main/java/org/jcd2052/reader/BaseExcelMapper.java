package org.jcd2052.reader;

import org.apache.commons.lang3.reflect.ConstructorUtils;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.jcd2052.reader.exception.NoDefaultConstructorException;
import org.jcd2052.reader.mapper.RawRowParser;
import org.jcd2052.reader.mapper.processor.IFieldProcess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class BaseExcelMapper implements IExcelMapper {
    private final List<IFieldProcess> baseFieldProcessors;

    @Autowired
    public BaseExcelMapper(List<IFieldProcess> baseFieldProcessors) {
        this.baseFieldProcessors = baseFieldProcessors;
    }

    public <T> List<T> convertObject(Class<T> objectType, List<Map<String, String>> rawTableData) {
        return rawTableData.stream().map(rawRowData -> {
            List<Field> fields = FieldUtils.getAllFieldsList(objectType);
            Map<Field, Object> mapping = new HashMap<>();
            T newInstance = createObject(objectType);
            baseFieldProcessors.forEach(process -> mapping.putAll(fields.stream()
                    .filter(process.getFilter())
                    .collect(Collectors.toMap(Function.identity(),
                            field -> process.getMapper(new RawRowParser(rawRowData, field.getType()))
                                    .apply(field)))));
            mapping.forEach((field, value) -> {
                ReflectionUtils.makeAccessible(field);
                ReflectionUtils.setField(field, newInstance, value);
            });
            return newInstance;
        }).collect(Collectors.toList());
    }

    public <T> T createObject(Class<T> objectType) {
        try {
            return ConstructorUtils.invokeConstructor(objectType);
        } catch (NoSuchMethodException | IllegalAccessException |
                 InvocationTargetException | InstantiationException exception) {
            String message = "%s class does not have the default constructor. Please add this one.";
            throw new NoDefaultConstructorException(String.format(message, objectType.getName()));
        }
    }
}
