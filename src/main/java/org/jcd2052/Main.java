package org.jcd2052;

import org.jcd2052.model.TestModel;
import org.jcd2052.reader.ExcelSheetReader;

public class Main {
    public static void main(String[] args) {
        System.out.println(new ExcelSheetReader("C:\\Users\\proje\\Desktop\\test.xlsx")
                .mapDataToObjects(TestModel.class));
    }
}