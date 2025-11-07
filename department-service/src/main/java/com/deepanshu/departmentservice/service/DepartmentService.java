package com.deepanshu.departmentservice.service;

import com.deepanshu.departmentservice.DepartmentServiceApplication;
import com.deepanshu.departmentservice.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartment();
    Department getDepartmentById(long id);

    Department createDepartment(Department department);
}
