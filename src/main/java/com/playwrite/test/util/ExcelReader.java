package com.playwrite.test.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static Object[][] readExcel(String fileName, String sheetName)
            throws IOException {

        List<Object[]> records = new ArrayList<>();

        try (InputStream inputStream =
                     ExcelReader.class.getResourceAsStream(
                             "/testdata/" + fileName);
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet sheet = workbook.getSheet(sheetName);
            DataFormatter formatter = new DataFormatter();

            // Skip header row
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String email = formatter.formatCellValue(
                        row.getCell(0)).trim();

                String name = formatter.formatCellValue(
                        row.getCell(1)).trim();

                if (email.isEmpty() && name.isEmpty()) {
                    continue;
                }

                records.add(new Object[]{email, name});
            }
        }

        return records.toArray(new Object[0][]);
    }
}