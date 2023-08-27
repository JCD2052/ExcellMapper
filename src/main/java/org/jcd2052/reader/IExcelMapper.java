package org.jcd2052.reader;

import java.util.List;
import java.util.Map;

public interface IExcelMapper {
    <T> List<T> convertObject(Class<T> objectType, List<Map<String, String>> rawTableData);

    <T> T createObject(Class<T> objectType);
}
