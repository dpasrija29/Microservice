package com.deepanshu.springbootsampleapp.controller;

import com.deepanshu.springbootsampleapp.entity.Employee;
import com.deepanshu.springbootsampleapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/employees")
@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployee();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable("id")int id){
        return employeeService.getEmployeeById(id);
    }
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeService.createEmployee(employee);
    }
    @PutMapping("/{id}")
    public  Employee updateEmployee (@PathVariable("id") int id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id,employee);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee (@PathVariable("id") int id){
        employeeService.deleteEmployee(id);
        return "employee deleted sucessfully";
    }

}
