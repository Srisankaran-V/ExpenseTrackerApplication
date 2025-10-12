package com.example.expenseTracker.controller;

import com.example.expenseTracker.dto.ExpenseDTO;
import com.example.expenseTracker.model.Expense;
import com.example.expenseTracker.service.ExpenseService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/{userId}/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;


    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;

    }

    @GetMapping()
    public ResponseEntity<List<ExpenseDTO>> getAllExpensesByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(expenseService.allExpense(userId));
    }

    @PostMapping()
    public ResponseEntity<String> addExpense(@RequestBody Expense expense){
        expenseService.addExpense(expense);
        System.out.println("Expense Added Successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body("Expense Added Successfully");
    }

    @DeleteMapping("/{expenseId}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long expenseId) {
        expenseService.removeExpense(expenseId);
        System.out.println("Expense Deleted Successfully");
        return ResponseEntity.ok("Expense Deleted Successfully");
    }

    @PutMapping("/{expenseId}")
    public ResponseEntity<ExpenseDTO> updateExpense(@PathVariable Long expenseId, @RequestBody Expense updatedExpense){
        ExpenseDTO updated = expenseService.updateExpense(expenseId, updatedExpense);

        return ResponseEntity.ok(updated);
    }

    @GetMapping("/category")
    public ResponseEntity<List<ExpenseDTO>> getExpenseByCategory(@PathVariable Long userId, @RequestParam String category){
        return ResponseEntity.ok(expenseService.getExpenseByCategory(userId, category));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<ExpenseDTO>> getExpenseByDateBetween(
            @PathVariable Long userId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        return ResponseEntity.ok(expenseService.getExpensesByUserIdAndDateBetween(userId, startDate, endDate));
    }

    @GetMapping("/summary/total")
    public ResponseEntity<BigDecimal> getSumOfExpense(@PathVariable Long userId) {
        return ResponseEntity.ok(expenseService.getSumOfExpensesByUserId(userId));
    }

    @GetMapping("/summary/monthly-total")
    public ResponseEntity<BigDecimal> getSumOfExpenseByMonthAndYear(@PathVariable Long userId, @RequestParam int month, @RequestParam int year)  {
        return ResponseEntity.ok(expenseService.getSumOfAllExpenseByUserIdAndMonth(userId, month, year));
    }
}
