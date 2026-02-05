package com.example.expensetracker;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "expenses")
public class Expenses {

    @Id
    private String expense_id;

    private String user_id;
    private String category_id;
    private float amount;
    private String description;
    private LocalDate expense_date;

    @Enumerated(EnumType.STRING)
    private ExpenseStatus status;
}
