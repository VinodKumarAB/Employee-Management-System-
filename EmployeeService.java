package com.EMS.EmployeeManagementSystem.eservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EMS.EmployeeManagementSystem.drepo.DepartmentRepo;
import com.EMS.EmployeeManagementSystem.model.Departments;
import com.EMS.EmployeeManagementSystem.model.Employees;
import com.EMS.EmployeeManagementSystem.repo.EmployeeRepo;

@Service

public class EmployeeService {
	
	@Autowired
    private EmployeeRepo erepo;

    @Autowired
    private DepartmentRepo drepo;

    // ✅ LIST
    public List<Employees> getAllEmployee() {
        return erepo.findAll();
    }

    // ✅ GET BY ID
    public Optional<Employees> getEmplyeeById(Long id) {
        return erepo.findById(id);
    }

    // ✅ SAVE (with department fix)
    public void saveEmployee(Employees emp) {

        if (emp.getDepartments() == null || emp.getDepartments().getId() == null) {
            throw new RuntimeException("Please select department");
        }

        Long deptId = emp.getDepartments().getId();

        Departments dept = drepo.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        emp.setDepartments(dept);

        erepo.save(emp);
    }

    // ✅ DELETE
    public void deleteEmployee(Long id) {
        erepo.deleteById(id);
    }
}