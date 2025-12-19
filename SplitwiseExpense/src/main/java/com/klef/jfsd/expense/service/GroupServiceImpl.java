package com.klef.jfsd.expense.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.jfsd.expense.model.Group;
import com.klef.jfsd.expense.repository.GroupRepository;
import com.klef.jfsd.expense.service.GroupService;

@Service
public class GroupServiceImpl implements GroupService {

    @Autowired
    private GroupRepository repo;

    public Group createGroup(Group group) {
        return repo.save(group);
    }

    public List<Group> getAllGroups() {
        return repo.findAll();
    }
}
