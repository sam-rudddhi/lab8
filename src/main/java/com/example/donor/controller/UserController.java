package com.example.donor.controller;

import com.example.donor.model.Donor;
import com.example.donor.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {

    @Autowired
    private DonorService donorService;

    // Show register page
    @GetMapping("/")
    public String showRegister(Model model) {
        model.addAttribute("donor", new Donor());
        return "register";
    }

    // Handle registration
    @PostMapping("/register")
    public String register(@ModelAttribute Donor donor,
                           RedirectAttributes redirectAttributes) {

        if (donor.getAge() < 18) {
            redirectAttributes.addFlashAttribute("error", "Age must be 18+");
            return "redirect:/";
        }

        donorService.registerDonor(donor);
        redirectAttributes.addFlashAttribute("success", "Registered successfully!");
        return "redirect:/login";
    }

    // Show login page
    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    // Handle login
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        RedirectAttributes redirectAttributes) {

        if (donorService.validateLogin(username, password)) {
            redirectAttributes.addFlashAttribute("name",
                    donorService.getDonor(username).getName());
            return "redirect:/welcome";
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid credentials!");
            return "redirect:/login";
        }
    }

    // Welcome page
    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }
}