package com.deepanshu.springboottestingdemo.service;

import com.deepanshu.springboottestingdemo.entity.Employee;
import com.deepanshu.springboottestingdemo.exception.ResourceNotFoundException;
import com.deepanshu.springboottestingdemo.repository.EmployeeRepository;
import com.deepanshu.springboottestingdemo.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class EmployeeServiceTest {

    private EmployeeRepository employeeRepository;

    private EmployeeService employeeService;

    private Employee employee;

    @BeforeEach
    public void setup(){
        employeeRepository= Mockito.mock(EmployeeRepository.class);
        employeeService=new EmployeeServiceImpl(employeeRepository);
        employee=Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Watson")
                .email("j@gmail.com")
                .build();
    }
    @Test
    public void givenEmployeeObject_whenSavedEmployee_thenReturnObject(){
        //given
        Employee employee=Employee.builder()
                .id(1L)
                .firstName("John")
                .lastName("Watson")
                .email("j@gmail.com")
                .build();
        BDDMockito.given(employeeRepository.findByEmail(employee.getEmail()))
                .willReturn(Optional.empty());
        BDDMockito.given(employeeRepository.save(employee))
                .willReturn(employee);

        //check mocking done successfully or not
        //System.out.println(employeeRepository);
        //System.out.println(employeeService);

        //when
        Employee savedEmployee=employeeService.saveEmployee(employee);
         assertThat(savedEmployee).isNotNull();

    }
    @Test
    public void givenEmployeeObject_whenSaveWithEmailNotPresent_thenReturnEmployeeObject(){
        //given
        BDDMockito.given(employeeRepository.findByEmail(employee.getEmail())
                ).willReturn(Optional.empty());
        BDDMockito.given(employeeRepository.save(employee)).willReturn(employee);
        Employee saveEmployee=employeeService.saveEmployee(employee);
        assertThat(saveEmployee).isNotNull();

    }
    @Test
    public void givenEmployeeExist_whenSaveWithEmail_thenThrowException(){
        BDDMockito.given(employeeRepository.findByEmail(employee.getEmail()))
                .willReturn(Optional.of(employee));

        org.junit.jupiter.api.Assertions.assertThrows(ResourceNotFoundException.class,()->{
            employeeService.saveEmployeeAndCheck(employee);
        });
        BDDMockito.verify(employeeRepository, Mockito.never()).save(Mockito.any(Employee.class));

    }

}