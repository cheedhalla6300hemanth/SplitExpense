package com.klef.jfsd.expense.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.jfsd.expense.model.Balance;

public interface BalanceRepository extends JpaRepository<Balance, Long> {
    List<Balance> findByFromUserOrToUser(Long fromUser, Long toUser);
}
