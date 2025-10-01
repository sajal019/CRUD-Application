package com.practiceProject.demoCrud.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeTest {

    @Test
    void testEmployeeGettersAndSetters() {
        Employee emp = new Employee();
        emp.setFirstName("John");
        emp.setLastName("Doe");
        emp.setEmail("john@doe.com");
        emp.setEmpId(101);

        assertEquals("John", emp.getFirstName());
        assertEquals("Doe", emp.getLastName());
        assertEquals("john@doe.com", emp.getEmail());
        assertEquals(101, emp.getEmpId());
    }

    @Test
    void testToStringFormat() {
        Employee emp = new Employee("John", "Doe", "john@doe.com");
        emp.setEmpId(101);
        String expected = "Employee [empId=101, firstName=John, lastName=Doe, email=john@doe.com]";
        assertTrue(emp.toString().contains("John"));
        assertTrue(emp.toString().contains("Doe"));
        assertTrue(emp.toString().contains("john@doe.com"));
    }
}
