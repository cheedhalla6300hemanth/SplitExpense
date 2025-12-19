package com.klef.jfsd.expense.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.klef.jfsd.expense.model.Group;
import com.klef.jfsd.expense.service.GroupService;

@Controller
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping("/creategroup")
    public ModelAndView createGroup() {
        return new ModelAndView("creategroup");
    }

    @PostMapping("/insertgroup")
    public ModelAndView insertGroup(Group group) {
        groupService.createGroup(group);

        ModelAndView mv = new ModelAndView("groupcreated");
        mv.addObject("message", "Group Created Successfully");
        return mv;
    }

    @GetMapping("/viewgroups")
    public ModelAndView viewGroups() {
        List<Group> groups = groupService.getAllGroups();
        ModelAndView mv = new ModelAndView("viewgroups");
        mv.addObject("groups", groups);
        return mv;
    }
    
}
