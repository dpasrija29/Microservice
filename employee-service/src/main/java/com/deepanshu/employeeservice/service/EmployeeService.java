package com.deepanshu.employeeservice.service;

import com.deepanshu.employeeservice.entity.Employee;
import com.deepanshu.employeeservice.payload.EmployeeDepartment;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployee();
    Employee getEmployeeById(Long id);

    Employee createEmployee(Employee employee);

    EmployeeDepartment getEmployeeWithDepartment(Long id);
}
