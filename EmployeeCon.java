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
import com.EMS.EmployeeManagementSystem.eservice.EmployeeService;
import com.EMS.EmployeeManagementSystem.model.Employees;

@Controller
@RequestMapping("/")
public class EmployeeCon {
	
	@Autowired
	private EmployeeService eser;
	@Autowired
	private DepartmentService dser;
	 @GetMapping
	    public String getAllEmployees(Model model) {
	        List<Employees> list = eser.getAllEmployee();
	        model.addAttribute("employees", list);   // ✅ FIXED NAME
	        return "employeelist";
	    }

	    // ADD FORM
	    @GetMapping("/add")
	    public String showEmployeeForm(Model model) {
	        model.addAttribute("employee", new Employees()); // ✅ FIXED
	        model.addAttribute("departments", dser.getAllDepartment()); // ✅ FIXED
	        return "employeeform";
	    }

	    // EDIT
	    @GetMapping("/edit/{id}")
	    public String editEmployee(@PathVariable Long id, Model model) {
	        Optional<Employees> emp = eser.getEmplyeeById(id);
	        if (emp.isPresent()) {
	            model.addAttribute("employee", emp.get()); // ✅ FIXED
	            model.addAttribute("departments", dser.getAllDepartment());
	            return "employeeform";
	        }
	        return "redirect:/";
	    }

	    // SAVE
	    @PostMapping("/save")
	    public String saveEmployee(@ModelAttribute("employee") Employees emp) {
	        eser.saveEmployee(emp);
	        return "redirect:/";
	    }

	    // DELETE
	    @GetMapping("/delete/{id}") // ✅ changed to GET (simple)
	    public String deleteEmployee(@PathVariable Long id) {
	        eser.deleteEmployee(id);
	        return "redirect:/";
	    }
	

}
