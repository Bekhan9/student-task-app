package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping({"/", "/students"})
    public String students(@RequestParam(value = "q", required = false) String q, Model model) {
        model.addAttribute("students", studentService.list(q));
        model.addAttribute("q", q == null ? "" : q);
        return "students";
    }

    @PostMapping("/students/add")
    public String add(@RequestParam String name,
                      @RequestParam String surname,
                      @RequestParam Integer exam) {
        studentService.add(name, surname, exam);
        return "redirect:/students";
    }
}
