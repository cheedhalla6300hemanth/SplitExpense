package com.klef.jfsd.expense.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.klef.jfsd.expense.model.User;
import com.klef.jfsd.expense.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public ModelAndView register() {
        return new ModelAndView("register");
    }

    @PostMapping("/insertuser")
    public ModelAndView insertUser(HttpServletRequest request) {
        User user = new User();
        user.setName(request.getParameter("name"));
        user.setEmail(request.getParameter("email"));
        user.setPassword(request.getParameter("password"));

        userService.register(user);

        ModelAndView mv = new ModelAndView("login");
        mv.addObject("message", "Registration Successful");
        return mv;
    }

    @PostMapping("/checklogin")
    public ModelAndView checkLogin(HttpServletRequest request) {

        ModelAndView mv = new ModelAndView();

        try {
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            User user = userService.login(email, password);

            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                mv.setViewName("dashboard");
            } else {
                mv.setViewName("login");
                mv.addObject("message", "Invalid Email or Password");
            }

        } catch (Exception e) {
            e.printStackTrace(); // VERY IMPORTANT
            mv.setViewName("login");
            mv.addObject("message", "Something went wrong");
        }

        return mv;
    }


    @GetMapping("/dashboard")
    public ModelAndView dashboard(HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return new ModelAndView("login");
        }

        ModelAndView mv = new ModelAndView("dashboard");
        mv.addObject("users", userService.getAllUsers());
        return mv;
    }


}
