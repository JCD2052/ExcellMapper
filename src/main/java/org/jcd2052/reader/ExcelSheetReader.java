package org.jcd2052.reader;

import lombok.SneakyThrows;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jcd2052.contextprovider.ApplicationContextProvider;

import java.io.FileInputStream;
import java.util.List;

public class ExcelSheetReader {
    private final Workbook workbook;
    private final Sheet sheet;
    private final ITable table;
    private final BaseExcelMapper mapper = ApplicationContextProvider.APPLICATION_CONTEXT_PROVIDER
            .getApplicationContext()
            .getBean(BaseExcelMapper.class);

    public ExcelSheetReader(String path) {
        this(path, 0);
    }

//    public ExcelSheetReader(String path, String sheetName) {
//        this.workbook = readFileAndGetWorkBook(path);
//        int index = workbook.getSheetIndex(sheetName);
//        this.sheet = workbook.getSheetAt(index);
//        this.table = new TableImpl(sheet);
//        this.mapper = new BaseExcelMapper();
//    }

    private ExcelSheetReader(String path, int sheetIndex) {
        this.workbook = readFileAndGetWorkBook(path);
        this.sheet = workbook.getSheetAt(sheetIndex);
        this.table = new TableImpl(sheet);
    }

    public <T> List<T> mapDataToObjects(Class<T> targetClass) {
        return mapper.convertObject(targetClass, table.getRawData());
    }

    @SneakyThrows
    private static Workbook readFileAndGetWorkBook(String path) {
        try (FileInputStream file = new FileInputStream(path)) {
            return new XSSFWorkbook(file);
        }
    }
}
