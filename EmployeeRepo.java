package com.EMS.EmployeeManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EMS.EmployeeManagementSystem.model.Employees;
@Repository
public interface EmployeeRepo extends JpaRepository<Employees,Long>{

}
