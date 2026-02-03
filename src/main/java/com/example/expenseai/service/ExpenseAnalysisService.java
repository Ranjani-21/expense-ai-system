package com.example.expenseai.service;

import com.example.expenseai.model.Expense;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseAnalysisService {

    public String analyze(List<Expense> expenses) {
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();

        if (total > 15000) {
            return "High spending detected. Consider reducing expenses.";
        }
        return "Spending is under control.";
    }
}