package com.employee.controller;

import java.net.URI;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.employee.dto.EmployeeRequest;
import com.employee.dto.EmployeeResponse;
import com.employee.model.Employee;
import com.employee.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	private final EmployeeService service;
	private final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	@SecurityRequirement(name = "bearerAuth")
	@Operation(summary = "Create a new employee")
	@PostMapping("/add")
	public ResponseEntity<EmployeeResponse> addEmployee(@Valid @RequestBody EmployeeRequest request) {
		logger.info("POST /api/employee/add payload: name={}, email={}, department={}", request.getName(),
				request.getEmail(), request.getDepartment());

		Employee saved = service.createEmployee(request);

		EmployeeResponse resp = new EmployeeResponse(saved.getId(), saved.getName(), saved.getEmail(),
				saved.getDepartment());
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(resp);
	}
}
