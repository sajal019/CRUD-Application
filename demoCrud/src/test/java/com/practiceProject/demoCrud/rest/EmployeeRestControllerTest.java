package com.practiceProject.demoCrud.rest;

import com.practiceProject.demoCrud.entity.Employee;
import com.practiceProject.demoCrud.exceptionhandling.EmployeeNotFoundException;
import com.practiceProject.demoCrud.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeRestController.class)
class EmployeeRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Test
    void testFindAllEmployees() throws Exception {
//        when(employeeService.findAll()).thenReturn(Collections.singletonList(new Employee()));
        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk());
    }

    @Test
    void testAddEmployee() throws Exception {
        Employee emp = new Employee();
        when(employeeService.save(any())).thenReturn(emp);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john@doe.com\"}"))
                .andExpect(status().isOk());
    }

    // Add similar tests for getEmployee, updateEmployee, deleteEmployee as needed


    @Test
    void testGetEmployeeById() throws Exception {
        Employee emp = new Employee();
        emp.setEmpId(1);
        emp.setFirstName("John");
        emp.setLastName("Doe");
        emp.setEmail("john@doe.com");
        when(employeeService.findById(1)).thenReturn(emp);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.empId").value(1))
                .andExpect(jsonPath("$.firstName").value("John"));
    }

    @Test
    void testUpdateEmployee() throws Exception {
        Employee emp = new Employee();
        emp.setEmpId(1);
        when(employeeService.save(any())).thenReturn(emp);

        mockMvc.perform(put("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"empId\":1,\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john@doe.com\"}"))
                .andExpect(status().isOk());
    }




    @Test
    void testDeleteNonExistingEmployee() throws Exception {
        // Mock deleteById to throw exception (simulate employee not found)
        doThrow(new EmployeeNotFoundException("Employee id: 1 not found.")).when(employeeService).deleteById(1);

        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNotFound());  // Expect HTTP 404 Not Found
    }

}
