package com.example.demo.controllers;

import com.example.demo.dao.UserInfo;
import com.example.demo.repositories.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class WelcomeController {

    @Autowired
    private UserInfoRepository userInfoRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @GetMapping("/")
    public String root() {
        return "login";
    }

    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    // handle login form — form posts to /login (POST)
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          Model model) {
        try {
            Optional<UserInfo> opt = userInfoRepository.findByUsername(username);
            if (opt.isPresent()) {
                UserInfo user = opt.get();
                if (passwordEncoder.matches(password, user.getPassword())) {
                    String fullName = user.getFirstname() + " " + user.getLastname();
                    model.addAttribute("name", fullName);
                    return "welcome";
                } else {
                    model.addAttribute("error", "Invalid password!");
                    return "login";
                }
            } else {
                model.addAttribute("error", "User not found! Please register.");
                return "login";
            }
        } catch (DataAccessException ex) {
            model.addAttribute("error", "Database error: " + ex.getMessage());
            return "login";
        } catch (Exception ex) {
            model.addAttribute("error", "Unexpected error: " + ex.getMessage());
            return "login";
        }
    }

    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String firstname,
                             @RequestParam String lastname,
                             @RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String confirmPassword,
                             Model model) {
        try {
            if (firstname.isEmpty() || lastname.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                model.addAttribute("error", "All fields are required!");
                return "register";
            }

            if (!password.equals(confirmPassword)) {
                model.addAttribute("error", "Passwords do not match!");
                return "register";
            }

            // password strength: min 8, uppercase, lowercase, digit, special
            if (password.length() < 8 ||
                    !password.matches(".*[A-Z].*") ||
                    !password.matches(".*[a-z].*") ||
                    !password.matches(".*\\d.*") ||
                    !password.matches(".*[@$!%*?&#].*")) {
                model.addAttribute("error", "Password must be at least 8 chars and include uppercase, lowercase, digit and special char.");
                return "register";
            }

            if (userInfoRepository.findByUsername(username).isPresent()) {
                model.addAttribute("error", "Username already exists!");
                return "register";
            }

            UserInfo u = new UserInfo();
            u.setFirstname(firstname);
            u.setLastname(lastname);
            u.setUsername(username);
            u.setPassword(passwordEncoder.encode(password));
            userInfoRepository.save(u);

            model.addAttribute("success", "Registration successful — please login.");
            return "login";
        } catch (DataAccessException ex) {
            model.addAttribute("error", "Database error: " + ex.getMessage());
            return "register";
        } catch (Exception ex) {
            model.addAttribute("error", "Unexpected error: " + ex.getMessage());
            return "register";
        }
    }

    // logout — simple GET to avoid CSRF complexity
    @GetMapping("/logout")
    public String logout(Model model) {
        model.addAttribute("success", "You have been logged out.");
        return "login";
    }
}
