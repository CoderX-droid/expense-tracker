package com.example.expensetracker;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "employees")
public class Employees {

    @Id
    private String user_id;

    private String user_name;
    private String user_email;
    private String user_department;
}
