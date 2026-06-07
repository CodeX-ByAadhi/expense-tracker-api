package com.aadhi.expense.service;

import com.aadhi.expense.model.Expense;
import com.aadhi.expense.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

@Service
public class ExpenseService {
    private final ExpenseRepository repo;
    public ExpenseService(ExpenseRepository repo) { this.repo = repo; }

    public List<Expense> getAll() { return repo.findAll(); }
    public Optional<Expense> getById(Long id) { return repo.findById(id); }
    public Expense save(Expense expense) { return repo.save(expense); }

    public Expense update(Long id, Expense data) {
        Expense e = repo.findById(id).orElseThrow(() -> new RuntimeException("Expense not found"));
        e.setTitle(data.getTitle());
        e.setCategory(data.getCategory());
        e.setAmount(data.getAmount());
        e.setExpenseDate(data.getExpenseDate());
        e.setPaymentMode(data.getPaymentMode());
        e.setNotes(data.getNotes());
        return repo.save(e);
    }

    public void delete(Long id) { repo.deleteById(id); }
    public List<Expense> byCategory(String category) { return repo.findByCategoryIgnoreCase(category); }

    public Map<String, Object> monthlySummary(int year, int month) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();
        List<Expense> list = repo.findByExpenseDateBetween(start, end);
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("month", ym.toString());
        map.put("total", repo.getTotalExpenseBetween(start, end));
        map.put("count", list.size());
        map.put("expenses", list);
        return map;
    }

    public Map<String, Object> dashboard() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("totalExpense", repo.getTotalExpense());
        map.put("totalRecords", repo.count());
        Map<String, Double> categorySummary = new LinkedHashMap<>();
        for (Object[] row : repo.getCategorySummary()) {
            categorySummary.put((String) row[0], (Double) row[1]);
        }
        map.put("categorySummary", categorySummary);
        return map;
    }
}
