package com.rahul.expense_tracker.service;

import com.rahul.expense_tracker.model.Expense;
import java.util.List;

public interface ExpenseService {
    Expense saveExpense(Expense expense);
    List<Expense> getAllExpenses();
    Expense getExpenseById(Long id);
    Expense updateExpense(Long id, Expense expense);
    void deleteExpense(Long id);
}
