package com.cubiclogics.utility;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FetchDetailsFromExcel {

	public static String getCellValue(String excelPath, String sheetName, String columnName, int rowNumber) {

		try (FileInputStream fis = new FileInputStream(excelPath); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);
			if (sheet == null) {
				throw new RuntimeException("Sheet not found: " + sheetName);
			}

			// Header row
			Row headerRow = sheet.getRow(0);
			if (headerRow == null) {
				throw new RuntimeException("Header row is missing");
			}

			int columnIndex = -1;

			for (Cell cell : headerRow) {
				if (cell.getStringCellValue().trim().equalsIgnoreCase(columnName.trim())) {
					columnIndex = cell.getColumnIndex();
					break;
				}
			}

			if (columnIndex == -1) {
				throw new RuntimeException("Column not found: " + columnName);
			}

			Row dataRow = sheet.getRow(rowNumber);
			if (dataRow == null) {
				return "";
			}

			Cell cell = dataRow.getCell(columnIndex);
			if (cell == null) {
				return "";
			}

			switch (cell.getCellType()) {
			case STRING:
				return cell.getStringCellValue();

			case NUMERIC:
				if (DateUtil.isCellDateFormatted(cell)) {
					return new SimpleDateFormat("yyyy-MM-dd").format(cell.getDateCellValue());
				}
				return String.valueOf(cell.getNumericCellValue());

			case BOOLEAN:
				return String.valueOf(cell.getBooleanCellValue());

			case FORMULA:
				return cell.getCellFormula();

			default:
				return "";
			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to read Excel cell value", e);
		}
	}
}
