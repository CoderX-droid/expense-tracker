package com.example.expensetracker;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeesController {

    private final EmployeesRepository employeesRepository;

    public EmployeesController(EmployeesRepository employeesRepository) { this.employeesRepository = employeesRepository; }

    @GetMapping
    public List<Employees> findAll() {
        return employeesRepository.findAll();
    }

    @PostMapping("/add")
    public Employees addEmployees(@RequestBody Employees employees) {
        return employeesRepository.save(employees);
    }

    @GetMapping("/{id}/expenses")
    public List<Map<String, Object>> viewExpense(@PathVariable String id) {
        return employeesRepository.findExpense(id);

    }
}