package com.deepanshu.employeeservice.service.impl;

import com.deepanshu.employeeservice.entity.Employee;
import com.deepanshu.employeeservice.payload.Department;
import com.deepanshu.employeeservice.payload.EmployeeDepartment;
import com.deepanshu.employeeservice.repository.EmployeeRepository;
import com.deepanshu.employeeservice.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private RestTemplate restTemplate;
    @Override
    public EmployeeDepartment getEmployeeWithDepartment(Long id) {

        Employee employee=employeeRepository.findById(id).get();
        Department department=restTemplate.getForObject("http://DEPARTMENT-SERVICE/api/departments/"+
                employee.getDepartmentId(), Department.class);

        EmployeeDepartment response=new EmployeeDepartment();
        response.setEmployee(employee);
        response.setDepartment(department);
                return response;
    }

    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).get();
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
}
