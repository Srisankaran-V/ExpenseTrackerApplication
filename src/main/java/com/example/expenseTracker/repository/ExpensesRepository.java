package com.example.expenseTracker.repository;

import com.example.expenseTracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExpensesRepository extends JpaRepository<Expense, Long> {

    Optional<Long> findUserIdByExpenseId(Long expenseId);

    Optional<Expense> findExpenseByExpenseId(Long expenseId);
    // To find the expense by User Id
    List<Expense> findAllExpenseByUsers_UserId(Long userId);

    // To find the expense by User Id and category
    List<Expense> findAllExpenseByUsers_UserIdAndCategory(Long userId, String Category);

    // To find the all expense between two dates
    List<Expense> findAllExpenseByUsers_UserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);

    @Query("SELECT SUM(E.amount) FROM Expense AS E WHERE E.users.userId = :userId")
    Optional<BigDecimal>  sumAllExpenseByUsers_UserId(Long userId);

    @Query("SELECT SUM(e.amount) " +
            "FROM Expense e " +
            "WHERE e.users.userId = :userId " +
            "AND EXTRACT(MONTH from e.date) = :month " +
            "AND EXTRACT(YEAR FROM e.date) = :year")
    Optional<BigDecimal> sumAllExpenseByUsers_UserIdAndMonth(Long userId, int month, int year);



}
