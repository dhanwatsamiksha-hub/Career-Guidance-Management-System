
package com.disha.controller;

import com.disha.model.User;
import com.disha.model.Career;
import com.disha.repository.UserRepository;
import com.disha.repository.CareerRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    private final UserRepository users;
    private final CareerRepository careers;

    public AdminController(UserRepository users, CareerRepository careers) {
        this.users = users;
        this.careers = careers;
    }

    private User current(HttpSession session) {
        Object id = session.getAttribute("userId");

        if (id == null) {
            return null;
        }

        return users.findById((Long) id).orElse(null);
    }

    private boolean isAdmin(HttpSession session) {
        User user = current(session);
        return user != null && "ADMIN".equals(user.getRole());
    }

    // Admin dashboard
    @GetMapping("/admin")
    public String admin(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("users", users.findAll());
        model.addAttribute("careers", careers.findAll());

        return "admin";
    }

    // Add career
    @PostMapping("/admin/careers/add")
    public String addCareer(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String skills,
            @RequestParam String category,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Career career = new Career(
                title, description, skills, category
        );

        careers.save(career);

        return "redirect:/admin";
    }

    // Open career edit page
    @GetMapping("/admin/careers/edit/{id}")
    public String editCareer(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Career career = careers.findById(id).orElse(null);

        if (career == null) {
            return "redirect:/admin";
        }

        model.addAttribute("career", career);

        return "edit-career";
    }

    // Update career
    @PostMapping("/admin/careers/update/{id}")
    public String updateCareer(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String skills,
            @RequestParam String category,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Career career = careers.findById(id).orElse(null);

        if (career == null) {
            return "redirect:/admin";
        }

        career.setTitle(title);
        career.setDescription(description);
        career.setSkills(skills);
        career.setCategory(category);

        careers.save(career);

        return "redirect:/admin";
    }

    // Delete career
    @PostMapping("/admin/careers/delete/{id}")
    public String deleteCareer(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        careers.deleteById(id);

        return "redirect:/admin";
    }
}
