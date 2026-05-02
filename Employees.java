package com.EMS.EmployeeManagementSystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="Employee99")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Employees {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;

    @Column(name="first_name")
    private String firstName;   // ✅ FIXED

    @Column(name="last_name")
    private String lastName;    // ✅ FIXED

    private String email;
    private Double salary;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Departments departments;
}
