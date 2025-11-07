package com.deepanshu.departmentservice.controller;

import com.deepanshu.departmentservice.entity.Department;
import com.deepanshu.departmentservice.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/departments")
@RestController
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments(){
        var data= departmentService.getAllDepartment();
        return new ResponseEntity<>(data, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<Department> getDepartment(@PathVariable("id") Long id){
        var data=departmentService.getDepartmentById(id);
        if (data!=null) {
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }
    @PostMapping
    public ResponseEntity<Department> createDepartment (@RequestBody Department department){
        var data=departmentService.createDepartment(department);
        return new ResponseEntity<>(data, HttpStatus.CREATED);
    }



}
