package com.MedicalStoreManagementSite.Controller;

import com.MedicalStoreManagementSite.Model.User;
import com.MedicalStoreManagementSite.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String processSignup(@ModelAttribute("user") User user, Model model) {
        try {
            System.out.println(">>> Attempting to save user: " + user.getEmail());

            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);

            System.out.println(">>> Saved successfully!");
            return "redirect:/login";

        } catch (Exception e) {
            System.out.println(">>> Error while saving user: " + e.getMessage());
            model.addAttribute("error", "Signup failed. Try a different email.");
            return "signup";
        }
    }
}
