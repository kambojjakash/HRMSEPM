package com.cubiclogics.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.cubiclogics.properties.ConfigProp;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class BulkUserExcelWriter {

	// private JsonFileReader jsonfilereader = new JsonFileReader();
	private static final String FILE_PATH = ConfigProp.BulkUserFile.getKey();
	private static final String SHEET_NAME = "Sheet1";
	public static String[] emailArray;

	public BulkUserExcelWriter() {
		JsonFileReader jsonfilereader = new JsonFileReader();

		List<String> emails = jsonfilereader.getArray("emails");

		emailArray = emails.toArray(new String[0]);

	}

	public static void writeBulkUsers() {

		try {
			FileInputStream fis = new FileInputStream(FILE_PATH);
			Workbook workbook = new XSSFWorkbook(fis);
			Sheet sheet = workbook.getSheet(SHEET_NAME);

			// ===== Delete all rows except header (row 0) =====
			int lastRow = sheet.getLastRowNum();
			for (int i = lastRow; i > 0; i--) {
				Row row = sheet.getRow(i);
				if (row != null) {
					sheet.removeRow(row);
				}
			}

			// ===== Write new data =====
			try {
				try {
					for (int i = 0; i < emailArray.length; i++) {
						Row row = sheet.createRow(i + 1); // start from row 1 (row 0 header)

						try {
							row.createCell(0).setCellValue(emailArray[i]);
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} // Email ID
						row.createCell(1).setCellValue("User"); // Role
						row.createCell(2).setCellValue("Male"); // Gender
						row.createCell(3).setCellValue("Full Time"); // Employee Type
						row.createCell(4).setCellValue("IT"); // Department
						row.createCell(5).setCellValue("System Engineer"); // Job Title
						row.createCell(6).setCellValue("Dubai"); // Location
						row.createCell(7).setCellValue("Nasdac"); // Company
						row.createCell(8).setCellValue("2024/03/25"); // Date of Joining
						row.createCell(9).setCellValue("1995/02/20"); // Date of Birth
						row.createCell(10).setCellValue("Active"); // User Status
						row.createCell(11).setCellValue("Licensed"); // User Type
					}
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			fis.close();

			FileOutputStream fos = new FileOutputStream(FILE_PATH);
			workbook.write(fos);
			fos.close();
			workbook.close();

			System.out.println("Bulk user Excel updated successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}