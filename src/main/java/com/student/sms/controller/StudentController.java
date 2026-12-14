package com.student.sms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {
    @GetMapping("/students")
    public String students() { return "redirect:/admin/students"; }
    @GetMapping("/students/new")
    public String add() { return "redirect:/admin/students/new"; }
}
