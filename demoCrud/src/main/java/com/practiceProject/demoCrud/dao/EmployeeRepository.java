package com.practiceProject.demoCrud.dao;

import com.practiceProject.demoCrud.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository< Employee, Integer> {
}
