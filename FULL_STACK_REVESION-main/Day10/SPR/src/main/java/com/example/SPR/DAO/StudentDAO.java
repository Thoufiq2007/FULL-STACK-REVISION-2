package com.example.SPR.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import com.example.SPR.Model.StudentEntity;
import com.example.SPR.Repository.StudentRepository;

@Repository
public class StudentDAO {

    private final StudentRepository studentRepository;

    public StudentDAO(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentEntity save(StudentEntity student) {
        return studentRepository.save(student);
    }

    public List<StudentEntity> findAll() {
        return studentRepository.findAll();
    }

    public Optional<StudentEntity> findById(int id) {
        return studentRepository.findById(id);
    }

    public void delete(StudentEntity student) {
        studentRepository.delete(student);
    }

    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    public Optional<StudentEntity> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    public List<StudentEntity> findByDepartment(String department) {
        return studentRepository.findByDepartmentIgnoreCase(department);
    }

    public List<StudentEntity> findByFeeStatus(String feeStatus) {
        return studentRepository.findByFeeStatusIgnoreCase(feeStatus);
    }
}
