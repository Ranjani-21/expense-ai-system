package com.example.expenseai.service;

import org.springframework.stereotype.Service;

@Service
public class ExpenseCategorizer {

    public String categorize(String description) {
        description = description.toLowerCase();

        if (description.contains("swiggy") || description.contains("restaurant"))
            return "Food";
        if (description.contains("uber") || description.contains("bus"))
            return "Transport";
        if (description.contains("amazon") || description.contains("flipkart"))
            return "Shopping";

        return "Others";
    }
}