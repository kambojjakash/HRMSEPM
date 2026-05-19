package com.cubiclogics.utility;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class TemplatesExcelWriter {

	public static void fillExcelFromUrl(String fileURL, String module, String sheetName, String templateName,
			String category) {

		String FilePath = fileURL;

		try {

			// ============================
			// 2. Load Workbook
			// ============================
			FileInputStream fis = new FileInputStream(FilePath);
			Workbook workbook = new XSSFWorkbook(fis);
			Sheet sheet = workbook.getSheet(sheetName);

			if (sheet == null) {
				throw new RuntimeException("Sheet not found: " + sheetName);
			}

			// ============================
			// 3. Clear Existing Data (Keep Header Row)
			// ============================
			int lastRow = sheet.getLastRowNum();

			for (int i = lastRow; i > 0; i--) {
				Row row = sheet.getRow(i);
				if (row != null) {
					sheet.removeRow(row);
				}
			}

			// ============================
			// 4. Create 4 New Rows
			// ============================
			for (int i = 1; i <= 4; i++) {

				Row row = sheet.createRow(i);

				row.createCell(0).setCellValue(templateName); // Template Name
				row.createCell(1).setCellValue(module); // Type
				row.createCell(2).setCellValue(category); // Category
				row.createCell(3).setCellValue(module + RandomStringUtils.randomAlphabetic(10)); // KRA
				row.createCell(4).setCellValue(25); // Weightage
				row.createCell(5).setCellValue(10); // Target
			}

			// ============================
			// 5. Write back to file
			// ============================
			fis.close();

			FileOutputStream fos = new FileOutputStream(FilePath);
			workbook.write(fos);
			workbook.close();
			fos.close();

			System.out.println("Excel updated successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void fillExcelFromUrlWithoutWeigtage(String fileURL, String module, String sheetName,
			String templateName, String category) {

		String FilePath = fileURL;

		try {

// ============================
// 2. Load Workbook
// ============================
			FileInputStream fis = new FileInputStream(FilePath);
			Workbook workbook = new XSSFWorkbook(fis);
			Sheet sheet = workbook.getSheet(sheetName);

			if (sheet == null) {
				throw new RuntimeException("Sheet not found: " + sheetName);
			}

// ============================
// 3. Clear Existing Data (Keep Header Row)
// ============================
			int lastRow = sheet.getLastRowNum();

			for (int i = lastRow; i > 0; i--) {
				Row row = sheet.getRow(i);
				if (row != null) {
					sheet.removeRow(row);
				}
			}

// ============================
// 4. Create 4 New Rows
// ============================
			for (int i = 1; i <= 4; i++) {

				Row row = sheet.createRow(i);

				row.createCell(0).setCellValue(templateName); // Template Name
				row.createCell(1).setCellValue(module); // Type
				row.createCell(2).setCellValue(category); // Category
				row.createCell(3).setCellValue(module + RandomStringUtils.randomAlphabetic(10)); // KRA
			}

// ============================
// 5. Write back to file
// ============================
			fis.close();

			FileOutputStream fos = new FileOutputStream(FilePath);
			workbook.write(fos);
			workbook.close();
			fos.close();

			System.out.println("Excel updated successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void fillRow(String filePath, String sheetName, Object... columnData) {

		if (columnData.length % 2 != 0) {
			throw new IllegalArgumentException("Column data must be in pairs: columnName, value");
		}

		try (FileInputStream fis = new FileInputStream(filePath); Workbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheet(sheetName);

			if (sheet == null) {
				throw new RuntimeException("Sheet not found: " + sheetName);
			}

			// ============================
			// 1. Read Header Row
			// ============================
			Row headerRow = sheet.getRow(0);
			if (headerRow == null) {
				throw new RuntimeException("Header row (row 0) is missing");
			}

			Map<String, Integer> columnMap = new HashMap<>();
			DataFormatter formatter = new DataFormatter();

			for (Cell cell : headerRow) {
				String header = normalize(formatter.formatCellValue(cell));
				columnMap.put(header, cell.getColumnIndex());
			}

			// 🔍 Debug headers
			System.out.println("=== Excel Headers ===");
			columnMap.forEach((k, v) -> System.out.println(k + " -> " + v));

			// ============================
			// 2. Get/Create Row 1
			// ============================
			Row row = sheet.getRow(1);
			if (row == null) {
				row = sheet.createRow(1);
			}

			// ============================
			// 3. Fill Data
			// ============================
			for (int i = 0; i < columnData.length; i += 2) {

				String inputColumn = normalize(String.valueOf(columnData[i]));
				Object value = columnData[i + 1];

				Integer colIndex = getColumnIndex(columnMap, inputColumn);

				if (colIndex == null) {
					throw new RuntimeException("Column not found: " + columnData[i]);
				}

				Cell cell = row.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);

				setCellValue(cell, value);
			}

			// ============================
			// 4. Save File
			// ============================
			try (FileOutputStream fos = new FileOutputStream(filePath)) {
				workbook.write(fos);
			}

			System.out.println("✅ Row updated successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ============================
	// Normalize Header/Text
	// ============================
	private static String normalize(String text) {
		return text.replace("\u00A0", " ") // remove non-breaking space
				.replaceAll("\\s+", " ") // remove extra spaces
				.trim().toLowerCase();
	}

	// ============================
	// Flexible Column Matching
	// ============================
	private static Integer getColumnIndex(Map<String, Integer> columnMap, String input) {

		// Exact match
		if (columnMap.containsKey(input)) {
			return columnMap.get(input);
		}

		// Partial match fallback
		for (String key : columnMap.keySet()) {
			if (key.contains(input)) {
				return columnMap.get(key);
			}
		}

		return null;
	}

	// ============================
	// Set Cell Value Safely
	// ============================
	private static void setCellValue(Cell cell, Object value) {

		if (value == null) {
			cell.setBlank();
			return;
		}

		if (value instanceof String) {
			cell.setCellValue((String) value);
		} else if (value instanceof Integer) {
			cell.setCellValue((Integer) value);
		} else if (value instanceof Double) {
			cell.setCellValue((Double) value);
		} else if (value instanceof Boolean) {
			cell.setCellValue((Boolean) value);
		} else {
			cell.setCellValue(value.toString());
		}
	}

}