package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private Map<Integer, Student> db = new HashMap<>();

    // CREATE
    public Student addStudent(Student student) {
        db.put(student.getId(), student);
        return student;
    }

    // READ ALL
    public List<Student> getAllStudents() {
        return new ArrayList<>(db.values());
    }

    // READ BY ID
    public Student getStudentById(int id) {
        return db.get(id);
    }

    // UPDATE
    public Student updateStudent(int id, Student student) {
        db.put(id, student);
        return student;
    }

    // DELETE
    public String deleteStudent(int id) {
        db.remove(id);
        return "Student deleted with id: " + id;
    }
}