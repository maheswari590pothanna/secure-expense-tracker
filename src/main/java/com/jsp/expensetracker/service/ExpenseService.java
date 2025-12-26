package com.jsp.expensetracker.service;

import com.jsp.expensetracker.entity.Expense;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
@Service
public interface ExpenseService {

    Expense addExpense(Expense expense, int userId);

    List<Expense> getAllExpenses(int userId);

    Expense getExpenseById(int expenseId, int userId);

    public void deleteExpense(int expenseId, int userId);

	Double getDailyExpense(int userId, LocalDate localDate);
}
