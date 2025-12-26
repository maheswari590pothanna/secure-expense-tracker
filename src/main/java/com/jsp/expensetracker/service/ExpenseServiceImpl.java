package com.jsp.expensetracker.service;

import com.jsp.expensetracker.entity.Expense;
import com.jsp.expensetracker.entity.User;
import com.jsp.expensetracker.exception.ResourceNotFoundException;
import com.jsp.expensetracker.exception.UnauthorizedAccessException;
import com.jsp.expensetracker.repository.ExpenseRepository;
import com.jsp.expensetracker.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

	@Autowired
	private ExpenseRepository expenseRepository;

	@Autowired
	private UserRepository userRepository;

	@Override
	public Expense addExpense(Expense expense, int userId) {

		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		expense.setUser(user);
		expense.setExpenseDate(LocalDate.now());

		return expenseRepository.save(expense);
	}

	@Override
	public List<Expense> getAllExpenses(int userId) {
		return expenseRepository.findByUserId(userId);
	}

	@Override
	public Expense getExpenseById(int expenseId, int userId) {

	    Expense expense = expenseRepository.findById(expenseId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Expense not found with id: " + expenseId));

	    if (expense.getUser().getId() != userId) {
	        throw new UnauthorizedAccessException("You are not allowed to access this expense");
	    }

	    return expense;
	}


	@Override
	public void deleteExpense(int expenseId, int userId) {

		Expense expense = getExpenseById(expenseId, userId);
		expenseRepository.delete(expense);
	}
   @Override
	public Double getDailyExpense(int userId, LocalDate date) {
        Double total = expenseRepository.calculateDailyExpense(userId, date);
        return total != null ? total : 0.0; // return 0 if no expense
    }
}
