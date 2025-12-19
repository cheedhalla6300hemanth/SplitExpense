package com.klef.jfsd.expense.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.jfsd.expense.model.Balance;
import com.klef.jfsd.expense.model.Expense;
import com.klef.jfsd.expense.model.ExpenseSplit;
import com.klef.jfsd.expense.model.GroupMember;
import com.klef.jfsd.expense.model.SplitType;
import com.klef.jfsd.expense.repository.BalanceRepository;
import com.klef.jfsd.expense.repository.ExpenseRepository;
import com.klef.jfsd.expense.repository.ExpenseSplitRepository;
import com.klef.jfsd.expense.repository.GroupMemberRepository;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired ExpenseRepository expenseRepo;
    @Autowired ExpenseSplitRepository splitRepo;
    @Autowired GroupMemberRepository memberRepo;
    @Autowired BalanceRepository balanceRepo;

    public void addExpense(Long groupId, Long paidBy, Double amount,
                           SplitType splitType, Map<Long, Double> splitData) {

        Expense exp = new Expense();
        exp.setGroupId(groupId);
        exp.setPaidBy(paidBy);
        exp.setAmount(amount);
        exp.setSplitType(splitType);
        expenseRepo.save(exp);

        List<GroupMember> members = memberRepo.findByGroupId(groupId);
        int n = members.size();

        for (GroupMember gm : members) {
            Long uid = gm.getUserId();
            double share = splitType == SplitType.EQUAL ? amount / n
                         : splitType == SplitType.EXACT ? splitData.get(uid)
                         : (splitData.get(uid) * amount) / 100;

            ExpenseSplit es = new ExpenseSplit();
            es.setExpenseId(exp.getId());
            es.setUserId(uid);
            es.setShare(share);
            splitRepo.save(es);

            if (!uid.equals(paidBy)) {
                Balance b = new Balance();
                b.setFromUser(uid);
                b.setToUser(paidBy);
                b.setAmount(share);
                balanceRepo.save(b);
            }
        }
    }

    public List<Balance> getBalances(Long userId) {
        return balanceRepo.findByFromUserOrToUser(userId, userId);
    }
}
