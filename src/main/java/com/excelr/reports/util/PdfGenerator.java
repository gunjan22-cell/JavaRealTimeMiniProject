package com.excelr.reports.util;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;
import java.lang.reflect.Field;
import java.util.List;

public class PdfGenerator<T> {

    private List<T> list;
    private Class<T> clazz;

    public PdfGenerator(List<T> list, Class<T> clazz) {
        this.list = list;
        this.clazz = clazz;
    }

    public void generatePdf(HttpServletResponse response) {
        Document document = new Document(PageSize.A4);
        try {
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            // Create table with column count = number of fields
            PdfPTable table = new PdfPTable(clazz.getDeclaredFields().length);
            Field[] fields = clazz.getDeclaredFields();

            // Add header row
            for (Field field : fields) {
                field.setAccessible(true);
                table.addCell(new Phrase(field.getName()));
            }

            // Add data rows
            for (T obj : list) {
                for (Field field : fields) {
                    field.setAccessible(true);
                    Object value = field.get(obj);
                    table.addCell(value != null ? value.toString() : "");
                }
            }

            document.add(table);
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
