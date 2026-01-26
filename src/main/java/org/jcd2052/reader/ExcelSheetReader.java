package org.jcd2052.reader;

import lombok.SneakyThrows;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.FileMagic;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jcd2052.reader.exception.NoSheetFoundByNameException;
import org.jcd2052.reader.mapper.processor.annotationprocessor.GeneralFieldProcessor;
import org.jcd2052.reader.mapper.processor.annotationprocessor.ColumnNameAnnotationProcessor;
import org.jcd2052.reader.mapper.processor.annotationprocessor.IndexAnnotationFieldProcessor;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ExcelSheetReader {
    private final ITable table;
    private final IExcelMapper mapper = new BaseExcelMapper(List.of(
            new ColumnNameAnnotationProcessor(),
            new IndexAnnotationFieldProcessor(),
            new GeneralFieldProcessor()));

    @SneakyThrows
    public static ExcelSheetReader fromInputStreamAndFirstSheet(InputStream inputStream) {
        return fromInputStreamAndSheetIndex(inputStream, 0);
    }

    @SneakyThrows
    public static ExcelSheetReader fromInputStreamAndSheetName(InputStream inputStream, String sheetName) {
        return fromInputStreamAndSheetIndex(inputStream, workbook -> getSheetByName(workbook, sheetName));
    }

    @SneakyThrows
    public static ExcelSheetReader fromInputStreamAndSheetIndex(InputStream inputStream, int sheetIndex) {
        return fromInputStreamAndSheetIndex(inputStream, workbook -> workbook.getSheetAt(sheetIndex));
    }

    public <T> List<T> mapDataToObjects(Class<T> targetClass) {
        return mapper.convertObject(targetClass, getRawData());
    }

    public List<Map<String, String>> getRawData() {
        return table.getRawData();
    }

    private ExcelSheetReader(ITable table) {
        this.table = table;
    }

    @SneakyThrows
    private static ExcelSheetReader fromInputStreamAndSheetIndex(
            InputStream inputStream,
            Function<Workbook, Sheet> sheetIndexFunction) {
        try (Workbook workbook = processWorkbook(inputStream)) {
            return new ExcelSheetReader(new TableImpl(sheetIndexFunction.apply(workbook)));
        }
    }

    @SneakyThrows
    private static Sheet getSheetByName(Workbook workbook, String sheetName) {
        List<Sheet> sheets = StreamSupport.stream(workbook.spliterator(), false).collect(Collectors.toList());
        return sheets.stream()
                .filter(s -> s.getSheetName().equals(sheetName))
                .findFirst()
                .orElseThrow(() -> new NoSheetFoundByNameException(String.format(
                        "Cannot find sheet with name %s from sheets:%n%s",
                        sheetName,
                        sheets.stream().map(Sheet::getSheetName).collect(Collectors.joining(", ")))));
    }

    @SneakyThrows
    private static Workbook processWorkbook(InputStream workbookInputStream) {
        InputStream inputStream = FileMagic.prepareToCheckMagic(workbookInputStream);
        FileMagic fileMagic = FileMagic.valueOf(inputStream);
        Workbook workbook = null;

        if (fileMagic == FileMagic.OOXML) {
            workbook = new XSSFWorkbook(inputStream);
        } else if (fileMagic == FileMagic.OLE2) {
            workbook = new HSSFWorkbook(inputStream);
        }
        return Optional.ofNullable(workbook).orElseThrow(() -> new RuntimeException("Invalid workbook data"));
    }
}
