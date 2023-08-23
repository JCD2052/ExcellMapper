package org.jcd2052.reader;

import java.util.List;
import java.util.Map;

public interface ITable {
    List<String> getHeaders();

    List<Map<String, String>> getRawData();
}
