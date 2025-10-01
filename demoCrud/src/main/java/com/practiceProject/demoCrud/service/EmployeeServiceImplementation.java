package com.practiceProject.demoCrud.service;

import com.practiceProject.demoCrud.dao.EmployeeRepository;
import com.practiceProject.demoCrud.entity.Employee;
import com.practiceProject.demoCrud.exceptionhandling.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class EmployeeServiceImplementation implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    //constructor injection
    @Autowired
    public EmployeeServiceImplementation(EmployeeRepository theEmployeeRepository){
        employeeRepository= theEmployeeRepository;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int theId) {
        Optional<Employee> result = employeeRepository.findById(theId);
        Employee theEmployee = null;
        if (result.isPresent()){
            theEmployee = result.get();
        }
        else{
            //we didn't find the employee with id
            throw new EmployeeNotFoundException("Employee not found: "+ theId);
        }
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {
        return employeeRepository.save(theEmployee);
    }

    @Override
    public void deleteById(int theId) {
        employeeRepository.deleteById(theId);
    }
}
