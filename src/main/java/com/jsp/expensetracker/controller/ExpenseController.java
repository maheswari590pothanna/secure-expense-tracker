package com.jsp.expensetracker.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jsp.expensetracker.entity.Expense;
import com.jsp.expensetracker.service.ExpenseService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // ✅ Add Expense
    @PostMapping("/user/{userId}")
    public ResponseEntity<Expense> addExpense(
            @PathVariable int userId,
            @Valid @RequestBody Expense expense) {
        System.out.println("expence"+expense.getAmount());
        System.out.println("expence"+expense.getCategory());
        System.out.println("expence"+expense.getTitle());
        Expense savedExpense = expenseService.addExpense(expense, userId);
        return ResponseEntity.ok(savedExpense);
    }

    // ✅ Get All Expenses of a User
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Expense>> getExpenses(
            @PathVariable int userId) {

        List<Expense> expenses = expenseService.getAllExpenses(userId);
        return ResponseEntity.ok(expenses);
    }

    // ✅ Get Expense by ID (with ownership check)
    @GetMapping("/{expenseId}/user/{userId}")
    public ResponseEntity<Expense> getExpenseById(
            @PathVariable int expenseId,
            @PathVariable int userId) {

        Expense expense = expenseService.getExpenseById(expenseId, userId);
        return ResponseEntity.ok(expense);
    }

    // ✅ Delete Expense
    @DeleteMapping("/{expenseId}/user/{userId}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable int expenseId,
            @PathVariable int userId) {

        expenseService.deleteExpense(expenseId, userId);
        return ResponseEntity.ok("Expense deleted successfully");
    }
    @GetMapping("/daily/{userId}")
    public ResponseEntity<Double> getDailyExpense(
            @PathVariable int userId
            ) {

        LocalDate localDate = LocalDate.now(); // "yyyy-MM-dd"
        Double total = expenseService.getDailyExpense(userId, localDate);
        return ResponseEntity.ok(total);
    }
}
