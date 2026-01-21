package com.proj.group_expense.service;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.proj.group_expense.entity.Expense;

@Service
public class ExportService {

    public byte[] exportExpensesToExcel(List<Expense> expenses) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); 
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            
            Sheet sheet = workbook.createSheet("Expenses");

            // Create a header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Expense ID", "Trip ID", "Paid By", "Amount", "Description", "Date"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            // Date formatter if needed
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            // Fill data rows
            int rowIdx = 1;
            for (Expense expense : expenses) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(expense.getId());
                row.createCell(1).setCellValue(expense.getTripId());
                row.createCell(2).setCellValue(expense.getPaidBy());
                row.createCell(3).setCellValue(expense.getAmount().doubleValue());
                row.createCell(4).setCellValue(expense.getDescription());
                // Format the date if it exists
                if(expense.getDate() != null) {
                    row.createCell(5).setCellValue(expense.getDate().toLocalDate().format(formatter));
                } else {
                    row.createCell(5).setCellValue("");
                }
            }

            // Auto-size all columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }
}
