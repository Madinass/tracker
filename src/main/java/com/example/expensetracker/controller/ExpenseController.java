package com.example.expensetracker.controller;

import com.example.expensetracker.dto.ExpenseDTO;
import com.example.expensetracker.model.Expense;
import com.example.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ExpenseController {

    private final ExpenseService expenseService;

    @GetMapping
    public List<Expense> getUserExpenses() {
        // Временно возвращаем все расходы без аутентификации
        return expenseService.getAllExpenses();
    }

    @PostMapping
    public Expense createExpense(@RequestBody ExpenseDTO expenseDTO) {
        // Временно создаем расход без привязки к пользователю
        return expenseService.createExpense(expenseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpense(@PathVariable String id) {
        try {
            expenseService.deleteExpense(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/monthly")
    public List<Expense> getMonthlyExpenses(@RequestParam int year,
                                            @RequestParam int month) {
        // Временно возвращаем все расходы за месяц
        return expenseService.getExpensesByMonth(year, month);
    }
}