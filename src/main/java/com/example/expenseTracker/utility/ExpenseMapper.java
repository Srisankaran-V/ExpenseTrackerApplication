package com.example.expenseTracker.utility;



import com.example.expenseTracker.dto.ExpenseDTO;
import com.example.expenseTracker.model.Expense;

public class ExpenseMapper {

    public static ExpenseDTO toDTO(Expense expense) {
        ExpenseDTO dto = new ExpenseDTO();
        dto.setExpenseId(expense.getExpenseId());
        dto.setUsersId(expense.getUsers().getUserId());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setDescription(expense.getDescription());
        dto.setDate(expense.getDate());
        dto.setCreatedAt(expense.getCreatedAt());
        return dto;
    }
}
