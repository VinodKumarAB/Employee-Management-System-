package com.EMS.EmployeeManagementSystem.dservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EMS.EmployeeManagementSystem.drepo.DepartmentRepo;
import com.EMS.EmployeeManagementSystem.model.Departments;
import com.EMS.EmployeeManagementSystem.model.Employees;

@Service
public class DepartmentService {
	 @Autowired
	   private DepartmentRepo drepo;
	   public List<Departments> getAllDepartment(){
		   return drepo.findAll();
	   }
	   public Optional<Departments>getDepartmentById(Long id){
		   return drepo.findById(id);
	   }
	   public void saveDepartment(Departments dep) {
		   drepo.save(dep);
	   }
		
	   public void deleteDepartment(Long id) {
		   drepo.deleteById(id);
	   }

}
