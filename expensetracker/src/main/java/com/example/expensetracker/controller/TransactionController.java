package com.example.expensetracker.controller;

import com.example.expensetracker.model.Transaction;
import com.example.expensetracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*") // allow frontend connection
public class TransactionController {

    @Autowired
    private TransactionRepository repository;

    // Get all transactions
    @GetMapping
    public List<Transaction> getAll() {
        return repository.findAll();
    }

    // Create a transaction
    @PostMapping
    public Transaction create(@RequestBody Transaction t) {
        if(t.getDate() == null) t.setDate(LocalDate.now());
        return repository.save(t);
    }


    // Delete a transaction
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // Update a transaction
    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id, @RequestBody Transaction t) {
        return repository.findById(id).map(existing -> {
            existing.setType(t.getType());
            existing.setCategory(t.getCategory());
            existing.setAmount(t.getAmount());
            existing.setNote(t.getNote());
            existing.setDate(t.getDate() != null ? t.getDate() : LocalDate.now());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
}
