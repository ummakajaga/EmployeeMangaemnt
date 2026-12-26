package com.example.employeemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	// 1. Get all employees
	@GetMapping
	public ResponseEntity<List<Employee>> getAllEmployee() {
		return ResponseEntity.ok(service.getAllEmployees());
	}

	// 2. Get employee by ID
	@GetMapping("/{Id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getEmployeeById(null));
	}

	// 3. Add employee
	@PostMapping()
	public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
		Employee savedEmployee = service.addEmployee(employee);

		return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
	}

	// 4. Update employee
	@PutMapping("/{Id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
		return ResponseEntity.ok(service.updateEmployee(id, employee));
	}

	// 5. Delete employee
	@DeleteMapping("/{Id}")
	public ResponseEntity DeleteEmployeeById(@PathVariable Long Id) {
		service.deleteEmployeeById(Id);
		return ResponseEntity.noContent().build();
	}
}
