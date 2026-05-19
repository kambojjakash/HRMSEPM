package com.cubiclogics.utility;

import java.io.FileInputStream;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class GetInputDataFromExcel {

    private static final String EXCEL_PATH =
            "src/main/java/com/cubiclogics/testdata/InputData.xlsx";

    public static HashMap<String, String> getRowDataByColumnNames(
            String sheetName,
            int rowNum,
            String... columnNames) {

        HashMap<String, String> dataMap = new HashMap<>();

        try (FileInputStream fis = new FileInputStream(EXCEL_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);
            Row dataRow = sheet.getRow(rowNum);

            for (String columnName : columnNames) {

                int colIndex = -1;

                for (Cell headerCell : headerRow) {
                    if (headerCell.getStringCellValue().trim()
                            .equalsIgnoreCase(columnName.trim())) {
                        colIndex = headerCell.getColumnIndex();
                        break;
                    }
                }

                if (colIndex != -1) {
                    Cell cell = dataRow.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    dataMap.put(columnName, getCellValueAsString(cell));
                } else {
                    dataMap.put(columnName, "");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel data", e);
        }

        return dataMap;
        
        
    }

    private static String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
    
    
    
}

