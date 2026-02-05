package com.example.expensetracker;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
public interface ExpensesRepository extends JpaRepository<Expenses, String> {

    @Query(value = "SELECT e.user_name, ex.* " +
            "FROM expenses ex " +
            "JOIN employees e ON ex.user_id = e.user_id "+
            "WHERE (:status IS NULL OR ex.status = :status)",
            nativeQuery = true)
    List<Map<String, Object>> findExpenseStatus(@Param("status") String status);

    @Modifying // Tells Spring this is an UPDATE/DELETE, not a SELECT
    @Transactional // Required for update queries
    @Query(value = "UPDATE expenses SET status = :status WHERE expense_id = :id", nativeQuery = true)
    void updateStatus(@Param("id") String id, @Param("status") String status);
}