package com.klef.jfsd.expense.service;

import java.util.List;

import com.klef.jfsd.expense.model.Group;

public interface GroupService {
    Group createGroup(Group group);
    List<Group> getAllGroups();
}
