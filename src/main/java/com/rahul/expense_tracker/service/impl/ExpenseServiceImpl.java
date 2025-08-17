package com.rahul.expense_tracker.service.impl;

import com.rahul.expense_tracker.model.Expense;
import com.rahul.expense_tracker.repository.ExpenseRepository;
import com.rahul.expense_tracker.service.ExpenseService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseServiceImpl(ExpenseRepository repository) {
        this.repository = repository;
    }

    @Override
    public Expense saveExpense(Expense expense) {
        return repository.save(expense);
    }

    @Override
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    @Override
    public Expense getExpenseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Expense updateExpense(Long id, Expense expense) {
        Optional<Expense> existing = repository.findById(id);
        if (existing.isPresent()) {
            Expense e = existing.get();
            e.setCategory(expense.getCategory());
            e.setAmount(expense.getAmount());
            e.setDate(expense.getDate());
            return repository.save(e);
        }
        return null;
    }

    @Override
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}
