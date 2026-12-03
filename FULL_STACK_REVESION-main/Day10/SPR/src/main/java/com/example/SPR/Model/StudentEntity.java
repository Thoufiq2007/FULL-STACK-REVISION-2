package com.example.SPR.Model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(max = 100)
    @Column(name = "student_name", nullable = false, length = 100)
    private String studentName;

    @NotBlank
    @Email
    @Size(max = 100)
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank
    @Size(max = 15)
    @Column(name = "phone_number", nullable = false, length = 15)
    private String phoneNumber;

    @NotBlank
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String department;

    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Integer year;

    @Column(name = "admission_date")
    private LocalDate admissionDate;

    @Size(max = 20)
    @Column(name = "fee_status", length = 20)
    private String feeStatus;

    public StudentEntity() {
    }

    public StudentEntity(Integer id, String studentName, String email, String phoneNumber,
                         String department, Integer year, LocalDate admissionDate, String feeStatus) {
        this.id = id;
        this.studentName = studentName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.year = year;
        this.admissionDate = admissionDate;
        this.feeStatus = feeStatus;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getFeeStatus() {
        return feeStatus;
    }

    public void setFeeStatus(String feeStatus) {
        this.feeStatus = feeStatus;
    }
}
