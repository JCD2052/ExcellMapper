package org.jcd2052.reader.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.jcd2052.reader.exception.NoColumnWithIndexException;

import java.util.List;
import java.util.Map;

public class RawRowParser {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private final Map<String, String> row;
    private final Class<?> targetType;

    public RawRowParser(Map<String, String> row, Class<?> targetType) {
        this.row = row;
        this.targetType = targetType;
    }

    public <T> T getParsedValueFromRow(int index) {
        if (index == -1) {
            throw new NoColumnWithIndexException("Cannot find an index: " + index);
        }
        String key = getColumnsList().get(index);
        String value = row.getOrDefault(key, getConvertedNullAsString());
        return parseObject(value);
    }

    public int getColumnIndex(String columnName) {
        return getColumnsList().indexOf(columnName);
    }

    private List<String> getColumnsList() {
        return List.copyOf(row.keySet());
    }

    @SuppressWarnings("unchecked")
    private <T> T parseObject(Object object) {
        if (targetType.equals(int.class) || targetType.equals(Integer.class))
            return (T) OBJECT_MAPPER.convertValue(OBJECT_MAPPER.convertValue(object, Double.class), targetType);
        return (T) OBJECT_MAPPER.convertValue(object, targetType);
    }

    private static String getConvertedNullAsString() {
        return OBJECT_MAPPER.convertValue(null, String.class);
    }
}
