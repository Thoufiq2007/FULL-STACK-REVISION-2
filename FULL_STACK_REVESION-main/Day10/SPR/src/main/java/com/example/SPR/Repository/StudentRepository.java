package com.example.SPR.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.SPR.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    boolean existsByEmail(String email);
    Optional<StudentEntity> findByEmail(String email);
    List<StudentEntity> findByDepartmentIgnoreCase(String department);
    List<StudentEntity> findByFeeStatusIgnoreCase(String feeStatus);
}
