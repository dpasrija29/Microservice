package com.deepanshu.springboottestingdemo.service;

import com.deepanshu.springboottestingdemo.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Employee employee,Long id);

    void deleteEmployee(Long id);

    Employee saveEmployeeAndCheck(Employee employee);
}
