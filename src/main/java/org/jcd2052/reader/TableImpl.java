package org.jcd2052.reader;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.jcd2052.reader.exception.EmptyTableException;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class TableImpl implements ITable {
    private final List<String> headers;
    private final List<Row> rows;

    public TableImpl(Sheet tableData) {
        this.rows = getRowsFromSheet(tableData);
        this.headers = getHeadersFromTable();
    }

    @Override
    public List<String> getHeaders() {
        return headers;
    }

    @Override
    public List<Map<String, String>> getRawData() {
        if (rows.size() <= 1) {
            return getRawDataIfOnlyHeadersExist();
        } else {
            return rows.subList(1, rows.size())
                    .stream()
                    .map(row -> headers.stream()
                            .collect(Collectors.toMap(columnName -> columnName, getCellToMapMapper(row))))
                    .collect(Collectors.toList());
        }
    }

    private Function<String, String> getCellToMapMapper(Row row) {
        return columnName -> {
            Cell cell = row.getCell(headers.indexOf(columnName));
            return cell != null ? cell.toString() : StringUtils.EMPTY;
        };
    }

    private List<Map<String, String>> getRawDataIfOnlyHeadersExist() {
        return List.of(headers.stream()
                .collect(Collectors.toMap(headerValue -> String.valueOf(headers.indexOf(headerValue)),
                        headerValue -> headerValue)));
    }

    private List<String> getHeadersFromTable() {
        return StreamSupport.stream(rows.stream()
                                .findFirst()
                                .orElseThrow(() -> new EmptyTableException("The table is empty")).spliterator(),
                        false)
                .map(Cell::toString)
                .collect(Collectors.toList());
    }

    private static List<Row> getRowsFromSheet(Sheet tableData) {
        return StreamSupport.stream(tableData.spliterator(), true)
                .collect(Collectors.toList());
    }
}
