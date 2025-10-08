package com.example.demo.controllers;

import com.example.demo.dao.UserInfo;
import com.example.demo.repositories.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WelcomeController {
    @Autowired
    private UserInfoRepository userInfoRepository;
    @GetMapping(value="/hello")
    public String loginPage(@RequestParam(value = "error", required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid username or password");
        }
        return "login"; // resolves to /WEB-INF/jsp/login.jsp
    }
    @PostMapping("dologin")
    public String doLogin(@RequestParam String username, @RequestParam String password, Model model) {
        // Simple in-memory check for demonstration
        UserInfo info = userInfoRepository.findByUsernameAndPassword(username, password);
        if (info==null){
            return "redirect:/login?error=true";
        }
        else {
            model.addAttribute("user", username);
            return "home"; // a simple home.jsp you might create
        }

    }
}
