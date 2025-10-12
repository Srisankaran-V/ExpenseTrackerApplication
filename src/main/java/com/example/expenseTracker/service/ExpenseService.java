//package com.example.expenseTracker.service;
//
//
//import com.example.expenseTracker.exception.ExpenseNotFoundException;
//import com.example.expenseTracker.exception.UserNotFoundException;
//import com.example.expenseTracker.model.Expense;
//import com.example.expenseTracker.model.Users;
//import com.example.expenseTracker.repository.ExpensesRepository;
//import com.example.expenseTracker.repository.UsersRepository;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.util.Date;
//import java.util.List;
//
//@Service
//public class ExpenseService {
//
//    private final ExpensesRepository expensesRepository;
//    private final UsersRepository usersRepository;
//
//    public  ExpenseService(UsersRepository usersRepository, ExpensesRepository expensesRepository){
//        this.expensesRepository = expensesRepository;
//        this.usersRepository = usersRepository;
//    }
//
//    public void addExpense(Expense expense){
//        Users users = usersRepository.findUsersByUserId(expense.getUsers().getUserId()).orElseThrow(()-> new UserNotFoundException("User Not Found"));
//        expense.setUsers(users);
//        expensesRepository.save(expense);
//    }
//    public Long getUserIdByExpenseId(Long expenseId){
//        return expensesRepository.findUserIdByExpenseId(expenseId).orElseThrow(
//                ()->new ExpenseNotFoundException("Expense Not Found")
//        );
//    }
//
//    public List<Expense> allExpense(Long userId){
//        return expensesRepository.findAllExpenseByUsers_UserId(userId);
//    }
//
//    public void removeExpense(Long expenseId) {
//        Expense expense = expensesRepository.findExpenseByExpenseId(expenseId).orElseThrow(
//                ()->new ExpenseNotFoundException("Expense Not Fount")
//        );
//
//        expensesRepository.delete(expense);
//
//    }
//
//    public Expense updateExpense(Long expenseId, Expense updatedExpense) {
//
//        Expense expense = expensesRepository.findExpenseByExpenseId(expenseId).orElseThrow(
//                ()->new ExpenseNotFoundException("Expense Not Found")
//        );
//        expense.setAmount(updatedExpense.getAmount());
//        expense.setCategory(updatedExpense.getCategory());
//        expense.setDate(updatedExpense.getDate());
//        expense.setDescription(updatedExpense.getDescription());
//        System.out.println("Expense Updated Successfully");
//        return expensesRepository.save(expense);
//    }
//
//    public List<Expense> getExpenseByCategory(Long userId, String category){
//        return expensesRepository.findAllExpenseByUsers_UserIdAndCategory(userId, category);
//    }
//
//    public List<Expense> getExpensesByUserIdAndDateBetween(Long userId, Date startDate, Date endDate){
//        return expensesRepository.findAllExpenseByUsers_UserIdAndDateBetween(userId, startDate, endDate);
//    }
//
//    public BigDecimal getSumOfExpensesByUserId(Long userId) {
//        return expensesRepository.sumAllExpenseByUsers_UserId(userId).orElse(BigDecimal.ZERO);
//
//    }
//
//    public BigDecimal getSumOfAllExpenseByUserIdAndMonth(Long userId, int month, int year) {
//        return expensesRepository.sumAllExpenseByUsers_UserIdAndMonth(userId, month, year).orElse(BigDecimal.ZERO);
//    }
//
//}

package com.example.expenseTracker.service;

import com.example.expenseTracker.dto.ExpenseDTO;
import com.example.expenseTracker.exception.ExpenseNotFoundException;
import com.example.expenseTracker.exception.UserNotFoundException;
import com.example.expenseTracker.utility.ExpenseMapper;
import com.example.expenseTracker.model.Expense;
import com.example.expenseTracker.model.Users;
import com.example.expenseTracker.repository.ExpensesRepository;
import com.example.expenseTracker.repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpensesRepository expensesRepository;
    private final UsersRepository usersRepository;

    public ExpenseService(UsersRepository usersRepository, ExpensesRepository expensesRepository) {
        this.expensesRepository = expensesRepository;
        this.usersRepository = usersRepository;
    }

    /** ✅ Add new expense for a user */
    public ExpenseDTO addExpense(Expense expense) {
        Long userId = expense.getUsers().getUserId();
        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));

        expense.setUsers(user);
        Expense saved = expensesRepository.save(expense);
        return ExpenseMapper.toDTO(saved);
    }

    /** ✅ Fetch all expenses for a given user */
    public List<ExpenseDTO> allExpense(Long userId) {
        return expensesRepository.findAllExpenseByUsers_UserId(userId)
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    /** ✅ Remove an expense safely */
    public void removeExpense(Long expenseId) {
        Expense expense = expensesRepository.findExpenseByExpenseId(expenseId)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: " + expenseId));
        expensesRepository.delete(expense);
    }

    /** ✅ Update expense details */
    public ExpenseDTO updateExpense(Long expenseId, Expense updatedExpense) {
        Expense expense = expensesRepository.findExpenseByExpenseId(expenseId)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: " + expenseId));

        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setDate(updatedExpense.getDate());
        expense.setDescription(updatedExpense.getDescription());

        Expense updated = expensesRepository.save(expense);
        return ExpenseMapper.toDTO(updated);
    }

    /** ✅ Fetch all expenses by category for a user */
    public List<ExpenseDTO> getExpenseByCategory(Long userId, String category) {
        return expensesRepository.findAllExpenseByUsers_UserIdAndCategory(userId, category)
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    /** ✅ Fetch all expenses by date range */
    public List<ExpenseDTO> getExpensesByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate) {
        return expensesRepository.findAllExpenseByUsers_UserIdAndDateBetween(userId, startDate, endDate)
                .stream()
                .map(ExpenseMapper::toDTO)
                .collect(Collectors.toList());
    }

    /** ✅ Get total sum of all expenses for a user */
    public BigDecimal getSumOfExpensesByUserId(Long userId) {
        return expensesRepository.sumAllExpenseByUsers_UserId(userId).orElse(BigDecimal.ZERO);
    }

    /** ✅ Get total sum for a specific month and year */
    public BigDecimal getSumOfAllExpenseByUserIdAndMonth(Long userId, int month, int year) {
        return expensesRepository.sumAllExpenseByUsers_UserIdAndMonth(userId, month, year)
                .orElse(BigDecimal.ZERO);
    }

    /** ✅ Utility - find userId by expenseId */
    public Long getUserIdByExpenseId(Long expenseId) {
        return expensesRepository.findUserIdByExpenseId(expenseId)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: " + expenseId));
    }
}
