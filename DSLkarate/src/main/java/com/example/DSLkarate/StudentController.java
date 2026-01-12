package com.example.DSLkarate;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    // Simulating a database using a Map
    private final Map<Integer, Map<String, Object>> students = new HashMap<>();
    private int idCounter = 1;

    // CREATE
    @PostMapping
    public Map<String, Object> addStudent(@RequestBody Map<String, Object> student) {
        int id = idCounter++;
        student.put("id", id);
        students.put(id, student);
        return student;
    }

    // READ ALL
    @GetMapping
    public List<Map<String, Object>> getAll() {
        return new ArrayList<>(students.values());
    }

    // READ ONE
    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable int id) {
        return students.getOrDefault(id, Collections.emptyMap());
    }

    // UPDATE
    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable int id, @RequestBody Map<String, Object> updatedData) {
        if (students.containsKey(id)) {
            updatedData.put("id", id);
            students.put(id, updatedData);
            return updatedData;
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        students.remove(id);
    }
}