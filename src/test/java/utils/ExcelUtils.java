package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Utility class to read/write Excel files
 */
public class ExcelUtils {

    private Workbook workbook; // Represents the Excel workbook
    private Sheet sheet;       // Represents the sheet we are working with

    // =========================
    // CONSTRUCTOR
    // =========================
    public ExcelUtils(String excelPath, String sheetName) {
        try {
            // Open Excel file from path
            FileInputStream fis = new FileInputStream("src/test/resources/pizzahut.xlsx");

            // Load the workbook
            workbook = new XSSFWorkbook(fis);

            // Load the sheet by name
            sheet = workbook.getSheet("Sheet1");

            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // READ CELL DATA
    // rowNum = row number (0-based)
    // colNum = column number (0-based)
    // =========================
    public String getCellData(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);       // Get row
        Cell cell = row.getCell(colNum);      // Get cell

        if (cell == null) return "";          // If cell is empty, return empty string

        // Convert cell type to String
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }

    // =========================
    // WRITE CELL DATA
    // =========================
    public void setCellData(int rowNum, int colNum, String value, String excelPath) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);

            Cell cell = row.getCell(colNum);
            if (cell == null) cell = row.createCell(colNum);

            cell.setCellValue(value);  // Set value to cell

            // Save changes to Excel file
            FileOutputStream fos = new FileOutputStream("src/test/resources/pizzahut.xlsx");
            workbook.write(fos);
            fos.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // CLOSE WORKBOOK
    // =========================
    public void closeWorkbook() {
        try {
            workbook.close(); // Close workbook to free resources
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
