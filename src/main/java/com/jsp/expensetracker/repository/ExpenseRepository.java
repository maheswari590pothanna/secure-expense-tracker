package com.jsp.expensetracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jsp.expensetracker.entity.Expense;
import com.jsp.expensetracker.entity.User;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {

	List<Expense> findByUser(User user);

	List<Expense> findByUserId(int userId);

	List<Expense> findByCategory(String category);

	@Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.id = :userId AND e.expenseDate = :date")
	Double calculateDailyExpense(int userId, LocalDate date);
}


