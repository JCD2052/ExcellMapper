package org.jcd2052.reader;

import lombok.SneakyThrows;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jcd2052.contextprovider.ApplicationContextProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ExcelSheetReader {
    private final ITable table;
    private final IExcelMapper mapper;

    public ExcelSheetReader(String path) {
        this(path, ApplicationContextProvider.APPLICATION_CONTEXT_PROVIDER
                .getApplicationContext()
                .getBean(BaseExcelMapper.class));
    }

    public ExcelSheetReader(String path, IExcelMapper mapper) {
        this(path, 0, mapper);
    }

    private ExcelSheetReader(String path, int sheetIndex, IExcelMapper mapper) {
        this.mapper = mapper;
        try (Workbook workbook = readFileAndGetWorkBook(path)) {
            Sheet sheet = workbook.getSheetAt(sheetIndex);
            this.table = new TableImpl(sheet);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    public <T> List<T> mapDataToObjects(Class<T> targetClass) {
        return mapper.convertObject(targetClass, getRawData());
    }

    public List<Map<String, String>> getRawData() {
        return table.getRawData();
    }

    @SneakyThrows
    private static Workbook readFileAndGetWorkBook(String path) {
        try (FileInputStream file = new FileInputStream(path)) {
            return new XSSFWorkbook(file);
        }
    }
}
