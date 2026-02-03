package com.example.expenseai.controller;

import com.example.expenseai.model.Expense;
import com.example.expenseai.repository.ExpenseRepository;
import com.example.expenseai.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class ExpenseController {

    private final ExpenseRepository repo;
    private final ExpenseCategorizer categorizer;
    private final ExpenseAnalysisService analysisService;
    private final ExpensePredictionService predictionService;

    public ExpenseController(ExpenseRepository repo,
                             ExpenseCategorizer categorizer,
                             ExpenseAnalysisService analysisService,
                             ExpensePredictionService predictionService) {
        this.repo = repo;
        this.categorizer = categorizer;
        this.analysisService = analysisService;
        this.predictionService = predictionService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<Expense> expenses = repo.findAll();
        model.addAttribute("expenses", expenses);
        model.addAttribute("analysis", analysisService.analyze(expenses));
        model.addAttribute("prediction", predictionService.predictNextMonth(expenses));
        return "dashboard";
    }

    @PostMapping("/add")
    public String addExpense(@RequestParam String description,
                             @RequestParam double amount) {
        Expense e = new Expense();
        e.setDescription(description);
        e.setAmount(amount);
        e.setCategory(categorizer.categorize(description));
        e.setDate(LocalDate.now());
        repo.save(e);
        return "redirect:/";
    }
}