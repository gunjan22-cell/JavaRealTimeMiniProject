package com.excelr.reports.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

public class ExcelGenerator<T> {

    private List<T> list;
    private Class<T> clazz;

    public ExcelGenerator(List<T> list, Class<T> clazz) {
        this.list = list;
        this.clazz = clazz;
    }

    public void generateExcel(HttpServletResponse response) throws IOException {
        Workbook workbook = new XSSFWorkbook();        // Create Excel workbook
        Sheet sheet = workbook.createSheet("Data");    // Create sheet

        // Create header row
        Row headerRow = sheet.createRow(0);
        Field[] fields = clazz.getDeclaredFields();
        int colNum = 0;
        for (Field field : fields) {
            field.setAccessible(true);
            Cell cell = headerRow.createCell(colNum++);
            cell.setCellValue(field.getName());      // Column name from field
        }

        // Fill data rows
        int rowNum = 1;
        for (T obj : list) {
            Row row = sheet.createRow(rowNum++);
            colNum = 0;
            for (Field field : fields) {
                field.setAccessible(true);
                Cell cell = row.createCell(colNum++);
                try {
                    Object value = field.get(obj);
                    cell.setCellValue(value != null ? value.toString() : "");
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }

        workbook.write(response.getOutputStream());  // Write Excel to response
        workbook.close();
    }
}
