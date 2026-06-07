package com.aadhi.expense.controller;

import com.aadhi.expense.model.Expense;
import com.aadhi.expense.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {
    private final ExpenseService service;
    public ExpenseController(ExpenseService service) { this.service = service; }

    @GetMapping
    public List<Expense> getAllExpenses() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpense(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) { return service.save(expense); }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        return service.update(id, expense);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteExpense(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Expense deleted successfully");
    }

    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(@PathVariable String category) { return service.byCategory(category); }

    @GetMapping("/summary/monthly")
    public Map<String, Object> monthlySummary(@RequestParam int year, @RequestParam int month) {
        return service.monthlySummary(year, month);
    }

    @GetMapping("/summary/dashboard")
    public Map<String, Object> dashboard() { return service.dashboard(); }
}
