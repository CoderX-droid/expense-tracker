package com.example.expensetracker;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "expense_categories")
public class Expense_categories {

    @Id
    private String user_id;

    private String user_name;
    private float monthly_budget_limit;
}