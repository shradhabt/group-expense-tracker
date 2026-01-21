package com.proj.group_expense.controller;


import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proj.group_expense.entity.Expense;
import com.proj.group_expense.service.ExportService;
import com.proj.group_expense.service.ExpenseService;

@RestController
@RequestMapping("/api/export")
public class ExportController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private ExportService exportService;

    // Endpoint to export expenses for a given trip as Excel
    @GetMapping("/{tripId}")
    public ResponseEntity<byte[]> exportTripExpenses(@PathVariable String tripId) {
        try {
            // Assume your ExpenseService has a method to get expenses by trip ID
            List<Expense> expenses = expenseService.getAllExpenses(tripId);
            byte[] excelData = exportService.exportExpensesToExcel(expenses);

            HttpHeaders headers = new HttpHeaders();
            headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=trip_" + tripId + "_expenses.xlsx");
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));

            return ResponseEntity.ok().headers(headers).body(excelData);
        } catch (IOException e) {
            // Log and return a proper error response
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}
