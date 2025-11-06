package com.example.expensetracker.repository;

import com.example.expensetracker.model.Income;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IncomeRepository extends MongoRepository<Income, String> {
    List<Income> findByDateBetween(LocalDate start, LocalDate end);
}