package com.example.SPR.Service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.SPR.DAO.StudentDAO;
import com.example.SPR.Model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public StudentEntity addStudent(StudentEntity student) {
        if (studentDAO.existsByEmail(student.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        student.setId(null);
        return studentDAO.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return studentDAO.findAll();
    }

    public StudentEntity getStudentById(int id) {
        return studentDAO.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    public StudentEntity updateStudent(int id, StudentEntity updatedStudent) {
        StudentEntity existingStudent = getStudentById(id);

        studentDAO.findByEmail(updatedStudent.getEmail()).ifPresent(found -> {
            if (!found.getId().equals(id)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
            }
        });

        existingStudent.setStudentName(updatedStudent.getStudentName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setPhoneNumber(updatedStudent.getPhoneNumber());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setYear(updatedStudent.getYear());
        existingStudent.setAdmissionDate(updatedStudent.getAdmissionDate());
        existingStudent.setFeeStatus(updatedStudent.getFeeStatus());

        return studentDAO.save(existingStudent);
    }

    public void deleteStudent(int id) {
        StudentEntity student = getStudentById(id);
        studentDAO.delete(student);
    }

    public List<StudentEntity> getStudentsByDepartment(String department) {
        return studentDAO.findByDepartment(department);
    }

    public List<StudentEntity> getStudentsByFeeStatus(String status) {
        return studentDAO.findByFeeStatus(status);
    }
}
