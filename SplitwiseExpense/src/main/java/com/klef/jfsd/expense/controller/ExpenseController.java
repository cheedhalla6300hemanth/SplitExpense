package com.klef.jfsd.expense.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.klef.jfsd.expense.model.Balance;
import com.klef.jfsd.expense.model.SplitType;
import com.klef.jfsd.expense.model.User;
import com.klef.jfsd.expense.service.ExpenseService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/addexpense")
    public ModelAndView addExpense() {
        return new ModelAndView("addexpense");
    }

    @PostMapping("/insertexpense")
    public ModelAndView insertExpense(HttpServletRequest request, HttpSession session) {

        User user = (User) session.getAttribute("user");

        Long groupId = Long.parseLong(request.getParameter("groupId"));
        Double amount = Double.parseDouble(request.getParameter("amount"));
        SplitType splitType = SplitType.valueOf(request.getParameter("splitType"));

        Map<Long, Double> splitData = new HashMap<>(); // fill from form if needed

        expenseService.addExpense(groupId, user.getId(), amount, splitType, splitData);

        ModelAndView mv = new ModelAndView("expensesuccess");
        mv.addObject("message", "Expense Added Successfully");
        return mv;
    }

    @GetMapping("/viewbalances")
    public ModelAndView viewBalances(HttpSession session) {
        User user = (User) session.getAttribute("user");

        List<Balance> balances = expenseService.getBalances(user.getId());
        ModelAndView mv = new ModelAndView("viewbalances");
        mv.addObject("balances", balances);
        return mv;
    }
}
