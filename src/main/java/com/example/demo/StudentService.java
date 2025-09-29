package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    public List<Student> list(String query) {
        if (query == null || query.isBlank()) return new ArrayList<>(students);
        String q = query.toLowerCase(Locale.ROOT).trim();
        return students.stream()
                .filter(s -> (s.getName() != null && s.getName().toLowerCase(Locale.ROOT).contains(q)) ||
                        (s.getSurname() != null && s.getSurname().toLowerCase(Locale.ROOT).contains(q)))
                .collect(Collectors.toList());
    }

    public void add(String name, String surname, Integer exam) {
        students.add(new Student(seq.getAndIncrement(), name, surname, exam));
    }
}
