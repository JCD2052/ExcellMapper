import lombok.SneakyThrows;
import org.jcd2052.reader.ExcelSheetReader;
import org.jcd2052.reader.exception.EmptyTableException;
import org.jcd2052.reader.exception.NoColumnWithNameException;
import org.jcd2052.reader.exception.NoDefaultConstructorException;
import org.jcd2052.reader.exception.NoSheetFoundByNameException;
import org.testng.Assert;
import org.testng.annotations.Test;
import testmodels.TestModelWithColumnName;
import testmodels.TestModelWithIndex;
import testmodels.TestModelWithWithoutNoArgsConstructor;

import java.io.FileInputStream;
import java.util.List;

public class MainTest {
    @Test(expectedExceptions = EmptyTableException.class)
    @SneakyThrows
    public void emptyTableTest() {
        ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testEmptyTable.xlsx"))
                .mapDataToObjects(TestModelWithColumnName.class);
    }

    @Test(expectedExceptions = NoColumnWithNameException.class)
    @SneakyThrows
    public void invalidStructureWithColumnNameTest() {
        ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testInvalidStructure.xlsx"))
                .mapDataToObjects(TestModelWithColumnName.class);
    }

    @Test(expectedExceptions = NoColumnWithNameException.class)
    @SneakyThrows
    public void validDataNoHeadersWithColumnNameTest() {
        ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testNoHeadersValidStructure.xlsx"))
                .mapDataToObjects(TestModelWithColumnName.class);
    }

    @Test
    @SneakyThrows
    public void validStructureWithHeadersWithColumnNameTest() {
        List<TestModelWithColumnName> actual =
                ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx"))
                        .mapDataToObjects(TestModelWithColumnName.class);
        List<TestModelWithColumnName> expected =
                List.of(new TestModelWithColumnName(1, 1.0, "qwerty123"),
                        new TestModelWithColumnName(2, 2.0, "qwerty123+1"),
                        new TestModelWithColumnName(3, 3.0, "qwerty123%;1ыф"));
        Assert.assertEquals(actual, expected);
    }

    @Test
    @SneakyThrows
    public void validStructureWithIndexTest() {
        List<TestModelWithIndex> actual =
                ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx"))
                        .mapDataToObjects(TestModelWithIndex.class);
        List<TestModelWithIndex> expected =
                List.of(new TestModelWithIndex(1, 1.0, "qwerty123"),
                        new TestModelWithIndex(2, 2.0, "qwerty123+1"),
                        new TestModelWithIndex(3, 3.0, "qwerty123%;1ыф"));
        Assert.assertEquals(actual, expected);
    }

    @Test
    @SneakyThrows
    public void validDataNoHeadersWithIndexTest() {
        List<TestModelWithIndex> actual = ExcelSheetReader.fromInputStreamAndFirstSheet(
                        new FileInputStream("src/test/resources/testNoHeadersValidStructure.xlsx"))
                .mapDataToObjects(TestModelWithIndex.class);
        List<TestModelWithIndex> expected =
                List.of(new TestModelWithIndex(1, 2.0, "qwerty"));
        Assert.assertEquals(actual, expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    @SneakyThrows
    public void invalidStructureWithIndexTest() {
        ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testInvalidStructure.xlsx"))
                .mapDataToObjects(TestModelWithIndex.class);
    }

    @Test(expectedExceptions = NoDefaultConstructorException.class)
    @SneakyThrows
    public void validStructureWithoutNoArgsConstructor() {
        ExcelSheetReader.fromInputStreamAndFirstSheet(new FileInputStream("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx"))
                .mapDataToObjects(TestModelWithWithoutNoArgsConstructor.class);
    }

    @Test
    @SneakyThrows
    public void withValidSheetName() {
        ExcelSheetReader.fromInputStreamAndSheetName(new FileInputStream("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx"), "Sheet1")
                .mapDataToObjects(TestModelWithIndex.class);
    }

    @Test(expectedExceptions = NoSheetFoundByNameException.class)
    @SneakyThrows
    public void withNonExistenceSheetName() {
        ExcelSheetReader.fromInputStreamAndSheetName(new FileInputStream("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx"), "Sheet1asdas")
                .mapDataToObjects(TestModelWithIndex.class);
    }
}