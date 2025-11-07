package com.deepanshu.springbootsampleapp.service;

import com.deepanshu.springbootsampleapp.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployee();
    Employee getEmployeeById(int id);

    Employee createEmployee(Employee employee);

    Employee updateEmployee(int id,Employee employee);

 void deleteEmployee(int id);
}
