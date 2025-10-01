package com.practiceProject.demoCrud.service;

import com.practiceProject.demoCrud.dao.EmployeeRepository;
import com.practiceProject.demoCrud.entity.Employee;
import com.practiceProject.demoCrud.exceptionhandling.EmployeeNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.Optional;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceImplementationTest {

    private EmployeeRepository employeeRepository;
    private EmployeeServiceImplementation employeeService;

    @BeforeEach
    void setup() {
        employeeRepository = mock(EmployeeRepository.class);
        employeeService = new EmployeeServiceImplementation(employeeRepository);
    }

    @Test
    void testFindAllReturnsEmployeeList() {
        when(employeeRepository.findAll()).thenReturn(Collections.singletonList(new Employee()));
        List<Employee> employees = employeeService.findAll();
        assertEquals(1, employees.size());
    }

    @Test
    void testFindByIdFound() {
        Employee emp = new Employee();
        when(employeeRepository.findById(1)).thenReturn(Optional.of(emp));
        assertEquals(emp, employeeService.findById(1));
    }

    @Test
    void testFindByIdNotFoundThrows() {
        when(employeeRepository.findById(2)).thenReturn(Optional.empty());
        assertThrows(EmployeeNotFoundException.class, () -> employeeService.findById(2));
    }

    @Test
    void testSaveEmployee() {
        Employee emp = new Employee();
        when(employeeRepository.save(emp)).thenReturn(emp);
        assertEquals(emp, employeeService.save(emp));
    }

    @Test
    void testDeleteById() {
        doNothing().when(employeeRepository).deleteById(1);
        employeeService.deleteById(1);
        verify(employeeRepository, times(1)).deleteById(1);

    }

}
