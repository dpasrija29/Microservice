package com.deepanshu.employeeservice.controller;

import com.deepanshu.employeeservice.entity.Employee;
import com.deepanshu.employeeservice.payload.EmployeeDepartment;
import com.deepanshu.employeeservice.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/employee")
@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @GetMapping
    public ResponseEntity<List<Employee>>getAllEmployees(){
        var data=employeeService.getAllEmployee();
        return new ResponseEntity<>(data, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        var data=employeeService.getEmployeeById(id);
        if(data!=null){
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        var data=employeeService.createEmployee(employee);
        return new ResponseEntity<>(null, HttpStatus.CREATED);
    }

    @GetMapping("/{id}/department")

    public ResponseEntity<EmployeeDepartment> getEmployeeWithDepartment(@PathVariable("id") Long empId){
        var data=employeeService.getEmployeeWithDepartment(empId);
        return  new ResponseEntity<>(data,HttpStatus.OK);
    }


}
