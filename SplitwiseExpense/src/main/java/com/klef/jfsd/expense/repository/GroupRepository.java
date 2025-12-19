package com.klef.jfsd.expense.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.jfsd.expense.model.Group;

public interface GroupRepository extends JpaRepository<Group, Long> { }

