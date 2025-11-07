package com.deepanshu.employeeservice.payload;

import com.deepanshu.employeeservice.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDepartment {
    private Employee employee;
    private  Department department;
}
