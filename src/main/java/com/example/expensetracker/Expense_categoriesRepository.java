package com.example.expensetracker;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface Expense_categoriesRepository extends JpaRepository<Expense_categories, String> {

    @Query(value = "SELECT COALESCE(SUM(amount), 0) " +
            "FROM expenses " +
            "WHERE category_id = :categoryId " +
            "AND TO_CHAR(expense_date, 'YYYY-MM') = :month",
            nativeQuery = true)
    Double findTotalByCategoryAndMonth(@Param("categoryId") String categoryId,
                                       @Param("month") String month);
}