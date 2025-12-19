package com.klef.jfsd.expense.service;

import java.util.List;
import java.util.Map;

import com.klef.jfsd.expense.model.Balance;
import com.klef.jfsd.expense.model.SplitType;

public interface ExpenseService {
    void addExpense(Long groupId, Long paidBy, Double amount,
                    SplitType splitType, Map<Long, Double> splitData);
    List<Balance> getBalances(Long userId);
}
