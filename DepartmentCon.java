package com.EMS.EmployeeManagementSystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.EMS.EmployeeManagementSystem.dservice.DepartmentService;
import com.EMS.EmployeeManagementSystem.model.Departments;
import com.EMS.EmployeeManagementSystem.model.Employees;

@Controller
@RequestMapping("/departments")
public class DepartmentCon {
	@Autowired
	private DepartmentService dser;
	@GetMapping
	public String getAllDepartmentForm(Model model) {
		List<Departments> dept=dser.getAllDepartment();
		model.addAttribute("dept", dept);
		return "departmentlist";
		
	}
	@GetMapping("/add")
	public String showDepartmentForm(Model model) {
		model.addAttribute("dept", new Departments());
		
		return "departmentform";
	}
	@GetMapping("/edit/{id}")
	public String shoeEditDepartment(@PathVariable Long id,Model model) {
		Optional<Departments> dept=dser.getDepartmentById(id);
		if(dept.isPresent()) {
			model.addAttribute("dept", dept.get());

          return "departmentform";
		}
		else {
			return "redirect:/dept";
		}
	}
	@PostMapping("/save")
	public String saveDepartment(@ModelAttribute("dept") Departments dept) {
		dser.saveDepartment(dept);
		return "redirect:/dept";
}

}
