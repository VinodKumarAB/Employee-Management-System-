package com.EMS.EmployeeManagementSystem.drepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EMS.EmployeeManagementSystem.model.Departments;
@Repository
public interface DepartmentRepo extends JpaRepository<Departments,Long>{

}
