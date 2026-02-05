package com.example.expensetracker;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpensesController {

    private final ExpensesRepository expensesRepository;

    public ExpensesController(ExpensesRepository expensesRepository) {this.expensesRepository = expensesRepository;}

    @GetMapping
    public List<Map<String, Object>> viewExpenseStatus(@RequestParam(required = false) String status) {
        return expensesRepository.findExpenseStatus(status);
    }

    @PostMapping("/add")
    public Expenses addExpense(@RequestBody Expenses expense) {
        return expensesRepository.save(expense);
    }

    @PutMapping("/{id}")
    public String updateExpenseStatus(@PathVariable String id, @RequestParam String status) {
        expensesRepository.updateStatus(id, status);
        return "Updated";
    }
}
