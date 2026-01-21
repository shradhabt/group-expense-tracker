package com.proj.group_expense.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proj.group_expense.entity.Expense;
import com.proj.group_expense.service.ExpenseService;


@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;
    
    @PostMapping("/add-expense")
    public ResponseEntity<Expense> createExpense(@RequestBody Expense expense){
    	Expense savedExpense=expenseService.addOrUpdateExpense(expense);
    	return ResponseEntity.ok(savedExpense);
    }

    @GetMapping("/{tripId}/all-expenses")
    public ResponseEntity<List<Expense>> getAllExpense(@PathVariable String tripId) {
         List<Expense> allExpense= expenseService.getAllExpenses(tripId);
        return ResponseEntity.ok(allExpense);
    }
//    @GetMapping("/{tripId}/total-expense")
//    public ResponseEntity<BigDecimal> getTotalExpense(@PathVariable String tripId) {
//        BigDecimal totalExpense = expenseService.getTotalExpense(tripId);
//        return ResponseEntity.ok(totalExpense);
//    }

//    @GetMapping("/{tripId}/fair-share")
//    public ResponseEntity<BigDecimal> getFairShare(@PathVariable String tripId) {
//        BigDecimal fairShare = expenseService.calculateFairShare(tripId);
//        return ResponseEntity.ok(fairShare);
//    }

    @GetMapping("/{tripId}/balances")
    public ResponseEntity<Map<String, BigDecimal>> getBalances(@PathVariable String tripId) {
        Map<String, BigDecimal> balances = expenseService.calculateBalances(tripId);
        return ResponseEntity.ok(balances);
    }
    
    @DeleteMapping("/{expenseId}")
    public ResponseEntity<String> deleteExpense(@PathVariable String expenseId){
    	expenseService.deleteExpense(expenseId);
    	return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    @GetMapping("/trip/{tripId}/expenses")
    public ResponseEntity<List<Expense>> getExpensesByDate(
            @PathVariable String tripId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        List<Expense> expenses = expenseService.getExpensesByDate(tripId, startDate, endDate);
        return ResponseEntity.ok(expenses);
    }
}