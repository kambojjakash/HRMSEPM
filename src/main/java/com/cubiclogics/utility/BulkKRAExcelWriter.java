package com.cubiclogics.utility;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BulkKRAExcelWriter {

	public static void fillKRAExcel(int numberOfRows, String kraColumnName, String category, String reference,
			String weightage) {

		String filePath = "src/main/java/com/cubiclogics/testdata/AddBulkKRA.xlsx";
		String sheetName = "Sheet1";

		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);

			// ---------- Rename first column header ----------
			Row headerRow = sheet.getRow(0);
			if (headerRow == null) {
				headerRow = sheet.createRow(0);
			}

			Cell headerCell = headerRow.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
			headerCell.setCellValue(kraColumnName);

			// ---------- Fill / override data ----------
			// Start from row 1 (data rows)
			for (int i = 1; i <= numberOfRows; i++) {

				Row row = sheet.getRow(i);
				if (row == null) {
					row = sheet.createRow(i);
				}

				// KRA(s)
				Cell kraCell = row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
				kraCell.setCellValue("KRA_" + RandomStringUtils.randomAlphabetic(10));

				// Category
				Cell categoryCell = row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
				categoryCell.setCellValue(category);

				// Reference
				Cell referenceCell = row.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
				referenceCell.setCellValue(reference);

				// Weightage
				Cell weightageCell = row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
				weightageCell.setCellValue(weightage);
			}

			// ---------- Write back (override file) ----------
			try (FileOutputStream fos = new FileOutputStream(filePath)) {
				workbook.write(fos);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	
	
	
	@Test()
	public void testexcelwriter()
    {
		fillKRAExcel(5, "KRA(Shan)", "Personal", "Not Required", "10");
    }
	
	
	public static void main(String[] args) {
		fillKRAExcel(5, "KRA(Sid)", "Personal", "Not Required", "10");
	}

	
	
	
	
}
