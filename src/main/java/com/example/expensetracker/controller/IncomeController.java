package com.example.expensetracker.controller;

import com.example.expensetracker.dto.IncomeDTO;
import com.example.expensetracker.model.Income;
import com.example.expensetracker.service.IncomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incomes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class IncomeController {

    private final IncomeService incomeService;

    @GetMapping
    public List<Income> getUserIncomes() {
        // Временно возвращаем все доходы без аутентификации
        return incomeService.getAllIncomes();
    }

    @PostMapping
    public Income createIncome(@RequestBody IncomeDTO incomeDTO) {
        // Временно создаем доход без привязки к пользователю
        return incomeService.createIncome(incomeDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteIncome(@PathVariable String id) {
        try {
            incomeService.deleteIncome(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/monthly")
    public List<Income> getMonthlyIncomes(@RequestParam int year,
                                          @RequestParam int month) {
        // Временно возвращаем все доходы за месяц
        return incomeService.getIncomesByMonth(year, month);
    }
}