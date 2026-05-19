package com.cubiclogics.utility;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class AddBulkGoalsExcelWriter {

    public static void fillGoalsExcel(int numberOfRows,
                                      String goalColumnName,
                                      String category,
                                      String targetUnit,
                                      String target,
                                      String weightage,
                                      String frequency,
                                      String startDate,
                                      String endDate) {

        String filePath = "src/main/java/com/cubiclogics/testdata/AddBulkGoals.xlsx";
        String sheetName = "Sheet1";

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            // ---------- Rename Goals column ----------
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                headerRow = sheet.createRow(0);
            }

            headerRow.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                     .setCellValue(goalColumnName);

            // ---------- Fill / override rows ----------
            for (int i = 1; i <= numberOfRows; i++) {

                Row row = sheet.getRow(i);
                if (row == null) {
                    row = sheet.createRow(i);
                }

                // Goals
                row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue("Goal_" + RandomStringUtils.randomAlphabetic(10));

                // Category
                row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(category);

                // Target Unit
                row.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(targetUnit);

                // Target
                row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(target);

                // Weightage
                row.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(weightage);

                // Due Date / Frequency
                row.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(frequency);

                // Start Date (MM/DD/YYYY)
                row.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(startDate);

                // End Date (MM/DD/YYYY)
                row.getCell(7, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .setCellValue(endDate);
            }

            // ---------- Write back to Excel ----------
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
 
    
    public static void main(String[] args) {
    	fillGoalsExcel(
    	        5,
    	        "Goals",
    	        "Performance",
    	        "Percentage",
    	        "90",
    	        "20",
    	        "Monthly",
    	        "01/15/2026",
    	        "12/31/2026"
    	);
	}
    
    
}
