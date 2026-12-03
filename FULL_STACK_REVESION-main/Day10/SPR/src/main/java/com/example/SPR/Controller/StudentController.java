package com.example.SPR.Controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.SPR.Model.StudentEntity;
import com.example.SPR.Service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentEntity addStudent(@Valid @RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentEntity getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentEntity updateStudent(@PathVariable int id,
                                       @Valid @RequestBody StudentEntity student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
    }

    @GetMapping("/department/{department}")
    public List<StudentEntity> getStudentsByDepartment(@PathVariable String department) {
        return service.getStudentsByDepartment(department);
    }

    @GetMapping("/fee-status/{status}")
    public List<StudentEntity> getStudentsByFeeStatus(@PathVariable String status) {
        return service.getStudentsByFeeStatus(status);
    }
}
