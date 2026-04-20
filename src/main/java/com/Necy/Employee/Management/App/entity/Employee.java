package com.Necy.Employee.Management.App.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import jakarta.validation.groups.Default;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private Long id;

    @Column(name = "firstName")
    @NotBlank(message = "First name cannot be blank")
    @Size(max = 50, message = "First name must be maximum of 50 characters")
    private String firstName;

    @Column(name = "lastName")
    @NotBlank(message = "Last name cannot be blank")
    @Size(max = 50, message = "Last name must be maximum of 50 characters")
    private String lastName;

    @Column(name = "email", unique = true)
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Department cannot be blank")
    @Size(max = 100, message = "Department must be maximum of 100 characters")
    @Column(name = "department")
    private String department;

    @Column(name = "salary")
    @NotNull(message = "Salary cannot be null")
    @DecimalMin(value = "0.00", message = "Salary must be greater than or equal to 0.0")
    private BigDecimal salary;

    @Column(name = "dateOfJoining")
    @NotNull(message = "Date of joining cannot be null")
    @PastOrPresent(message = "Date of joining must be in the past or present")
    private LocalDate dateOfJoining;

    @Column(name = "active")
    @NotNull(message = "Active cannot be null")
    private Boolean active = true;

    @Column(name = "createdAt", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;
}
