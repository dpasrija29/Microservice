package com.deepanshu.springbootsampleapp.service.impl;

import com.deepanshu.springbootsampleapp.entity.Employee;
import com.deepanshu.springbootsampleapp.repository.EmployeeRepository;
import com.deepanshu.springbootsampleapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(int id) {
        return employeeRepository.findById(id).get();
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }


    @Override
    public Employee updateEmployee(int id, Employee employee) {
        Employee saveEmployee= employeeRepository.findById(id).get();
        saveEmployee.setName(employee.getName());
        saveEmployee.setEmail(employee.getEmail());
        return employeeRepository.save(saveEmployee);
    }

    @Override
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}
