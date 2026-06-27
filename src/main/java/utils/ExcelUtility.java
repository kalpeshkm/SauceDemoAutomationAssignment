package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtility {

    private Workbook workbook;
    private Sheet sheet;

    // Constructor
    public ExcelUtility(String excelPath, String sheetName) {

        try {

            FileInputStream fis = new FileInputStream(excelPath);

            workbook = new XSSFWorkbook(fis);

            sheet = workbook.getSheet(sheetName);

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    // Get Total Rows
    public int getRowCount() {

        return sheet.getLastRowNum();

    }

    // Get Total Columns
    public int getColumnCount() {

        return sheet.getRow(0).getLastCellNum();

    }

    // Read Cell Data
    public String getCellData(int rowNum, int colNum) {

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));

    }

    // Close Workbook
    public void closeWorkbook() {

        try {

            workbook.close();

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}