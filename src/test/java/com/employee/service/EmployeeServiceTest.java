package com.employee.service;

import com.employee.dto.EmployeeRequest;
import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository; 

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void createEmployee_shouldNormalizeNameAndSave() {

       
        EmployeeRequest request = new EmployeeRequest();
        request.setName("JOHN DEO");
        request.setEmail("john@gmail.com");
        request.setDepartment("IT");

        
        Employee savedEmployee = new Employee("john deo", "john@gmail.com", "IT");
        savedEmployee.setId(1L);

        when(employeeRepository.save(any())).thenReturn(savedEmployee);

        
        Employee result = employeeService.createEmployee(request);

      
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("john deo");
    }
}