import org.jcd2052.reader.ExcelSheetReader;
import org.jcd2052.reader.exception.EmptyTableException;
import org.testng.Assert;
import org.testng.annotations.Test;
import testmodels.TestModelWithColumnName;
import testmodels.TestModelWithIndex;

import java.util.List;

public class MainTest {
    @Test(expectedExceptions = EmptyTableException.class)
    public void emptyTableTest() {
        new ExcelSheetReader("src/test/resources/testEmptyTable.xlsx")
                .mapDataToObjects(TestModelWithColumnName.class);
        Assert.fail();
    }

    // need to add custom exception
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void invalidStructureWithColumnNameTest() {
        new ExcelSheetReader("src/test/resources/testInvalidStructure.xlsx")
                .mapDataToObjects(TestModelWithColumnName.class);
        Assert.fail();
    }

    @Test
    public void validDataNoHeadersWithColumnNameTest() {
        List<TestModelWithColumnName> result =
                new ExcelSheetReader("src/test/resources/testNoHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithColumnName.class);
        System.out.println(result); // need to rework with equals
        Assert.assertFalse(result.isEmpty());
    }

    @Test
    public void validStructureWithHeadersWithColumnNameTest() {
        List<TestModelWithColumnName> result =
                new ExcelSheetReader("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithColumnName.class);
        System.out.println(result); // need to rework with equals
        Assert.assertFalse(result.isEmpty());
    }

    @Test
    public void validStructureWithIndexTest() {
        List<TestModelWithIndex> result =
                new ExcelSheetReader("src/test/resources/testMultipleColumnsWithHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithIndex.class);
        System.out.println(result); // need to rework with equals
        Assert.assertFalse(result.isEmpty());
    }

    @Test
    public void validDataNoHeadersWithIndexTest() {
        List<TestModelWithIndex> result =
                new ExcelSheetReader("src/test/resources/testNoHeadersValidStructure.xlsx")
                        .mapDataToObjects(TestModelWithIndex.class);
        System.out.println(result); // need to rework with equals
        Assert.assertFalse(result.isEmpty());
    }

    // need to add custom exception
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void invalidStructureWithIndexTest() {
        new ExcelSheetReader("src/test/resources/testInvalidStructure.xlsx")
                .mapDataToObjects(TestModelWithColumnName.class);
        Assert.fail();
    }
}
