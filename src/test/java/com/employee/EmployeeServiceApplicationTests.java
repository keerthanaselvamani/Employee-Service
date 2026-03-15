/*
 * package com.employee;
 * 
 * import static org.junit.jupiter.api.Assertions.assertEquals; import static
 * org.junit.jupiter.api.Assertions.assertNotNull; import static
 * org.mockito.ArgumentMatchers.any;
 * 
 * import org.junit.jupiter.api.Test; import org.mockito.Mockito; import
 * org.springframework.boot.test.context.SpringBootTest;
 * 
 * import com.employee.dto.EmployeeRequest; import com.employee.model.Employee;
 * import com.employee.repository.EmployeeRepository; import
 * com.employee.service.EmployeeService;
 * 
 * @SpringBootTest class EmployeeServiceApplicationTests {
 * 
 * // @Test // void contextLoads() { // }
 * 
 * @Test void createEmployee_normalizesNameAndSaves() { EmployeeRepository repo
 * = Mockito.mock(EmployeeRepository.class); EmployeeService service = new
 * EmployeeService(repo);
 * 
 * EmployeeRequest req = new EmployeeRequest(); req.setName("John DEo");
 * req.setEmail("john.deo@gmail.com"); req.setDepartment("IT");
 * 
 * Mockito.when(repo.save(any(Employee.class))).thenAnswer(inv -> { Employee e =
 * inv.getArgument(0); e.setId(1L); return e; });
 * 
 * Employee saved = service.createEmployee(req); assertNotNull(saved);
 * assertEquals(1L, saved.getId()); assertEquals("john deo", saved.getName());
 * assertEquals("john.deo@gmail.com", saved.getEmail()); }
 * 
 * }
 */