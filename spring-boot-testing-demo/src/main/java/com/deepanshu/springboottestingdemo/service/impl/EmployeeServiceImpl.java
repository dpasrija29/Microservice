package com.deepanshu.springboottestingdemo.service.impl;

import com.deepanshu.springboottestingdemo.entity.Employee;
import com.deepanshu.springboottestingdemo.exception.ResourceNotFoundException;
import com.deepanshu.springboottestingdemo.repository.EmployeeRepository;
import com.deepanshu.springboottestingdemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        Employee saveEmployee=employeeRepository.save(employee);
        return saveEmployee;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).get();
    }

    @Override
    public Employee updateEmployee(Employee employee ,Long id) {
        Employee employee1=employeeRepository.findById(id).get();
        employee.setId(employee1.getId());
        employee.setEmail(employee1.getEmail());
        employee.setFirstName(employee1.getFirstName());
        employee.setLastName(employee1.getLastName());
        return employee;
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);

    }

    @Override
    public Employee saveEmployeeAndCheck(Employee employee) {
        Optional<Employee> saveEmployee=employeeRepository.findByEmail(employee.getEmail());
        if(saveEmployee.isPresent()){
            throw new ResourceNotFoundException("employee already exists with given email "+employee.getEmail());
        }
        return employeeRepository.save(employee);
    }
}
