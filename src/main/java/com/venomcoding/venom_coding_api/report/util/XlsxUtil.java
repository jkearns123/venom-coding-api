package com.venomcoding.venom_coding_api.report.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class XlsxUtil {
    public XlsxUtil() {
    }

    public static byte[] toXlsxBytes(String sheetName, String[] headers, List<String[]> rows) {
        try (Workbook wb = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = wb.createSheet(sheetName);

            CellStyle headerStyle = wb.createCellStyle();
            Font font = wb.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Row headerRow = sheet.createRow(0);
            for (int c = 0; c < headers.length; c++) {
                Cell cell = headerRow.createCell(c);
                cell.setCellValue(headers[c]);
                cell.setCellStyle(headerStyle);
            }

            int r = 1;
            for (String[] row : rows) {
                Row excelRow = sheet.createRow(r++);
                for (int c = 0; c < row.length; c++) {
                    excelRow.createCell(c).setCellValue(row[c] == null ? "" : row[c]);
                }
            }

            sheet.createFreezePane(0, 1);

            for (int c = 0; c < headers.length; c++) {
                sheet.autoSizeColumn(c);
            }

            wb.write(out);
            return out.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("Failed to generate XLSX", e);
        }
    }
}
