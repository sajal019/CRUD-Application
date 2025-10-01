package com.practiceProject.demoCrud.rest;

import com.practiceProject.demoCrud.entity.Employee;
import com.practiceProject.demoCrud.exceptionhandling.EmployeeNotFoundException;
import com.practiceProject.demoCrud.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private final EmployeeService employeeService;


    //constructor injection
    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService){
        employeeService = theEmployeeService;
    }

    //endpoint
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }


    // endpoint for emp details by id
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){
        Employee theEmployee = employeeService.findById(employeeId);

        if(theEmployee == null){
            throw new EmployeeNotFoundException("Cannot find: "+employeeId+" not found.");
        }
        return theEmployee;
    }


    // endpoint to create new emp
    @PostMapping("/employees")
    public Employee addEmployee( @RequestBody Employee theEmployee){
        return employeeService.save(theEmployee);
    }



    // end point to update an emp
    @PutMapping("/employees")
    public Employee updateEmployee( @RequestBody Employee theEmployee){

        return employeeService.save(theEmployee);
    }


    // end point for deleting an emp
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){
        Employee theEmployee = employeeService.findById(employeeId);
        if(theEmployee == null){
            throw new EmployeeNotFoundException("Employee id: "+employeeId+" not found.");
        }
        employeeService.deleteById(employeeId);

        return "Deleted employee, id: "+ employeeId;
    }

}
