package com.example.expensetracker;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface EmployeesRepository extends JpaRepository<Employees, String> {

    @Query(value = "SELECT e.user_name, ex.* " +
            "FROM expenses ex " +
            "JOIN employees e ON ex.user_id = e.user_id "+
            "WHERE (ex.user_id = :id)",
            nativeQuery = true)
    List<Map<String, Object>> findExpense(@Param("id") String id);
}