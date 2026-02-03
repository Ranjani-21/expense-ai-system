package com.example.expenseai.service;

import com.example.expenseai.model.Expense;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpensePredictionService {

    public double predictNextMonth(List<Expense> expenses) {
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .average()
                .orElse(0);
    }
}