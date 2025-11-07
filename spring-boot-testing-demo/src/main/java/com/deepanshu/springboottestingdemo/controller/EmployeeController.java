package com.deepanshu.springboottestingdemo.controller;

import com.deepanshu.springboottestingdemo.entity.Employee;
import com.deepanshu.springboottestingdemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/employee")
@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeService.saveEmployee(employee);
    }

    @GetMapping
    public List <Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }
}
