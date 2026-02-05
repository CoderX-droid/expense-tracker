package com.example.expensetracker;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class Expense_categoriesController {

    private Expense_categoriesRepository expense_categoriesRepository;

    public Expense_categoriesController(Expense_categoriesRepository expense_categoriesRepository) {
        this.expense_categoriesRepository = expense_categoriesRepository;
    }

    @GetMapping
    public List<Expense_categories> getAllExpense_categories() { return expense_categoriesRepository.findAll(); }

    @PostMapping("/add")
    public Expense_categories addExpense_categories(@RequestBody Expense_categories expense_categories) {
        return expense_categoriesRepository.save(expense_categories);
    }

    @GetMapping("/{id}/spending")
    public Double getCategorySpending(@PathVariable String id, @RequestParam String month) {
        return expense_categoriesRepository.findTotalByCategoryAndMonth(id, month);
    }
}
