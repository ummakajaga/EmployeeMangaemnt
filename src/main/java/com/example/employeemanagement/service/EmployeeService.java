package com.example.employeemanagement.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}

	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	public Employee getEmployeeById(Long Id) {
		return repository.findById(Id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	public Employee addEmployee(Employee employee) {
		return repository.save(employee);

	}

	public Employee updateEmployee(Long Id, Employee employee) {
		Employee existingEmployee = getEmployeeById(Id);

		existingEmployee.setName(employee.getName());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setSalary(employee.getSalary());

		return repository.save(existingEmployee);
	}

	public void deleteEmployeeById(Long id) {
		// TODO Auto-generated method stub

        Employee employee = getEmployeeById(id);

        repository.delete(employee);
	}
	
	

}
