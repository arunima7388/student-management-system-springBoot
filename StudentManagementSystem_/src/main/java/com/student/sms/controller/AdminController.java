package com.student.sms.controller;

import com.student.sms.entity.Student;
import com.student.sms.service.StudentService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {
    private final StudentService service;
    public AdminController(StudentService service) { this.service = service; }

    @GetMapping({"/", "/admin/login"})
    public String login(HttpSession session) {
        if (Boolean.TRUE.equals(session.getAttribute("ADMIN_LOGGED_IN"))) return "redirect:/admin";
        return "admin-login";
    }

    @PostMapping("/admin/login")
    public String loginSubmit(@RequestParam String username, @RequestParam String password,
                              HttpSession session, Model model) {
        String adminUser = System.getenv().getOrDefault("SMS_ADMIN_USERNAME", "admin");
        String adminPass = System.getenv().getOrDefault("SMS_ADMIN_PASSWORD", "admin123");
        if (adminUser.equals(username) && adminPass.equals(password)) {
            session.setAttribute("ADMIN_LOGGED_IN", true);
            session.setAttribute("ADMIN_USERNAME", username);
            return "redirect:/admin";
        }
        model.addAttribute("error", "Invalid username or password");
        return "admin-login";
    }

    @GetMapping("/admin")
    public String dashboard(Model model) {
        model.addAttribute("studentCount", service.count());
        model.addAttribute("activeCount", service.activeCount());
        model.addAttribute("inactiveCount", service.inactiveCount());
        model.addAttribute("graduatedCount", service.graduatedCount());
        model.addAttribute("recentStudents", service.recent());
        return "admin-dashboard";
    }

    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login?logout";
    }

    @GetMapping("/admin/students")
    public String students(@RequestParam(required=false) String keyword, Model model) {
        model.addAttribute("students", service.search(keyword));
        model.addAttribute("keyword", keyword);
        return "admin-students";
    }

    @GetMapping("/admin/students/new")
    public String newStudent(Model model) {
        Student s = new Student();
        s.setJoiningDate(java.time.LocalDate.now());
        s.setStatus("ACTIVE");
        model.addAttribute("student", s);
        model.addAttribute("pageTitle", "Add Student");
        return "student-form";
    }

    @GetMapping("/admin/students/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id));
        model.addAttribute("pageTitle", "Edit Student");
        return "student-form";
    }

    @PostMapping("/admin/students/save")
    public String save(@Valid @ModelAttribute("student") Student student, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", student.getId() == null ? "Add Student" : "Edit Student");
            return "student-form";
        }
        service.save(student);
        return "redirect:/admin/students?saved";
    }

    @GetMapping("/admin/students/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "student-view";
    }

    @PostMapping("/admin/students/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/students?deleted";
    }
}
