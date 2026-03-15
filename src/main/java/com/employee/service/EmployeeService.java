package com.employee.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.employee.dto.EmployeeRequest;
import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private final EmployeeRepository repo;

	public EmployeeService(EmployeeRepository repo) {
		this.repo = repo;
	}

	@Transactional
	public Employee createEmployee(EmployeeRequest req) {
		// normalize name to lower case as requested
		String normalizedName = req.getName().trim().toLowerCase();
		Employee e = new Employee(normalizedName, req.getEmail().trim(), req.getDepartment().trim());
		return repo.save(e);
	}
}
