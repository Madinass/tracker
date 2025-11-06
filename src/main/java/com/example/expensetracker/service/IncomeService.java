package com.example.expensetracker.service;

import com.example.expensetracker.dto.IncomeDTO;
import com.example.expensetracker.model.Income;
import com.example.expensetracker.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncomeService {

    private final IncomeRepository incomeRepository;

    public List<Income> getAllIncomes() {
        return incomeRepository.findAll();
    }

    public Income createIncome(IncomeDTO incomeDTO) {
        Income income = new Income();
        income.setDescription(incomeDTO.getDescription());
        income.setAmount(incomeDTO.getAmount());
        income.setDate(incomeDTO.getDate());
        income.setCategory(incomeDTO.getCategory());
        income.setCreatedAt(LocalDate.now());
        income.setUpdatedAt(LocalDate.now());

        return incomeRepository.save(income);
    }

    public void deleteIncome(String id) {
        Income income = incomeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Income not found"));
        incomeRepository.delete(income);
    }

    public List<Income> getIncomesByMonth(int year, int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        return incomeRepository.findByDateBetween(start, end);
    }
}