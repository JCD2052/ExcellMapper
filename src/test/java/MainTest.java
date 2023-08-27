import org.jcd2052.reader.ExcelSheetReader;
import org.jcd2052.reader.exception.EmptyTableException;
import org.jcd2052.reader.exception.NoColumnWithNameException;
import org.jcd2052.reader.exception.NoDefaultConstructorException;
import org.testng.Assert;
import org.testng.annotations.Test;
import testmodels.TestModelWithColumnName;
import testmodels.TestModelWithIndex;
import testmodels.TestModelWithWithoutNoArgsConstructor;

import java.util.List;

public class MainTest {
    @Test(expectedExceptions = EmptyTableException.class)
    public void emptyTableTest() {
        new ExcelSheetReader("src/test/resources/testEmptyTable.xlsx")
                .mapDataToObjects(TestModelWithColumnName.class);
        Assert.fail();
    }

    @Test(expectedExceptions = NoColumnWithNameException.class)
    public void invalidStructureWithColumnNameTest() {
        new ExcelSheetReader("src/test/resources/testInvalidStructure.xlsx")
                .mapDataToObjects(TestModelWithColumnName.class);
        Assert.fail();
    }

    @Test(expectedExceptions = NoColumnWithNameException.class)
    public void validDataNoHeadersWithColumnNameTest() {
        List<TestModelWithColumnName> actual =
                new ExcelSheetReader("src/test/resources/testNoHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithColumnName.class);
        System.out.println(actual);
        List<TestModelWithColumnName> expected =
                List.of(new TestModelWithColumnName(1, 2.0, "qwerty"));
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void validStructureWithHeadersWithColumnNameTest() {
        List<TestModelWithColumnName> actual =
                new ExcelSheetReader("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithColumnName.class);
        System.out.println(actual);
        List<TestModelWithColumnName> expected =
                List.of(new TestModelWithColumnName(1, 1.0, "qwerty123"),
                        new TestModelWithColumnName(2, 2.0, "qwerty123+1"),
                        new TestModelWithColumnName(3, 3.0, "qwerty123%;1ыф"));
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void validStructureWithIndexTest() {
        List<TestModelWithIndex> actual =
                new ExcelSheetReader("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithIndex.class);
        System.out.println(actual);
        List<TestModelWithIndex> expected =
                List.of(new TestModelWithIndex(1, 1.0, "qwerty123"),
                        new TestModelWithIndex(2, 2.0, "qwerty123+1"),
                        new TestModelWithIndex(3, 3.0, "qwerty123%;1ыф"));
        Assert.assertEquals(actual, expected);
    }

    @Test
    public void validDataNoHeadersWithIndexTest() {
        List<TestModelWithIndex> actual =
                new ExcelSheetReader("src/test/resources/testNoHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithIndex.class);
        System.out.println(actual);
        List<TestModelWithIndex> expected =
                List.of(new TestModelWithIndex(1, 2.0, "qwerty"));
        Assert.assertEquals(actual, expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void invalidStructureWithIndexTest() {
        new ExcelSheetReader("src/test/resources/testInvalidStructure.xlsx")
                .mapDataToObjects(TestModelWithIndex.class);
        Assert.fail();
    }

    @Test(expectedExceptions = NoDefaultConstructorException.class)
    public void validStructureWithoutNoArgsConstructor() {
        new ExcelSheetReader("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx")
                .mapDataToObjects(TestModelWithWithoutNoArgsConstructor.class);
        Assert.fail();
    }
}