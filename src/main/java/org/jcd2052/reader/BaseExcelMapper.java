package org.jcd2052.reader;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.apache.commons.lang3.reflect.ConstructorUtils;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.jcd2052.annotation.ExcelCell;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BaseExcelMapper implements IExcelMapper {
    private static final Class<ExcelCell> excelAnnotationClass = ExcelCell.class;

    @Override
    public <T> List<T> convertObject(Class<T> objectType, List<Map<String, String>> rawTableData) {
        return rawTableData.stream().map(raw -> {
                    List<Field> fields = FieldUtils.getAllFieldsList(objectType);
                    T newInstance = createObject(objectType);
                    fields.forEach(field -> {
                        if (field.isAnnotationPresent(excelAnnotationClass)) {
                            ExcelCell excelCell = field.getAnnotation(excelAnnotationClass);
                        }
                        String columnName = field.isAnnotationPresent(ExcelCell.class)
                                ? field.getAnnotation(ExcelCell.class).columnName() : field.getName();
                        String value = raw.getOrDefault(columnName, parseObject(String.class, null));
                        Object parsedValue = parseObject(field.getType(), value);
                        ReflectionUtils.makeAccessible(field);
                        ReflectionUtils.setField(field, newInstance, parsedValue);
                    });
                    return newInstance;
                })
                .collect(Collectors.toList());
    }

    private static <T> T parseObject(Class<T> targetClass, Object object) {
        ObjectMapper objectMapper = new ObjectMapper();
        if (targetClass.equals(int.class) || targetClass.equals(Integer.class)) {
            return objectMapper.convertValue(objectMapper.convertValue(object, Double.class), targetClass);
        } else {
            return objectMapper.convertValue(object, targetClass);
        }
    }

    @SneakyThrows
    private static <T> T createObject(Class<T> objectType) {
        return ConstructorUtils.invokeConstructor(objectType);
    }
}
