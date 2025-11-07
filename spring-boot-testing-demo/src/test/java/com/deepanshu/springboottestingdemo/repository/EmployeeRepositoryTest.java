package com.deepanshu.springboottestingdemo.repository;

import com.deepanshu.springboottestingdemo.entity.Employee;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
class EmployeeRepositoryTest {
    @Autowired
    private EmployeeRepository employeeRepository;

    public void give_when_then(){
        //given -precondition or setup

        //when-action or the behaviour that we are going to test

        //then-verify the test



    }
    @Test
public void givenEmployeeObject_whenSave_thenReturnSavedEmployee(){
        //given
    Employee employee=Employee.builder()
            .firstName("John")
            .lastName("Watson")
            .email("j@gmail.com")
            .build();

    //when

    Employee savedEmployee=employeeRepository.save(employee);
    //verify
    assertThat(savedEmployee).isNotNull();
    assertThat(savedEmployee.getId()).isGreaterThan(0);
}
@Test
    public void givenEmployeeList_whenFindAll_thenEmployeeList(){
        Employee employee1=Employee.builder()
                .firstName("John")
                .lastName("Watson")
                .email("j@gmail.com")
                .build();

        Employee employee2=Employee.builder()
                .firstName("Mark")
                .lastName("Smith")
                .email("m@gmail.com")
                .build();
        employeeRepository.save(employee1);
        employeeRepository.save(employee2);
    List<Employee> employeeList=employeeRepository.findAll();
    assertThat(employeeList).isNotNull();
    assertThat(employeeList.size()).isEqualTo(2);
}
    @Test
    public void givenEmployeeObject_whenFindByEmail_returnEmailObject(){
        //given
        Employee employee=Employee.builder()
                .firstName("John")
                .lastName("Watson")
                .email("j@gmail.com")
                .build();

        employeeRepository.save(employee);
        //when
        Employee employeeDb=employeeRepository.findByEmail(employee.getEmail()).get();
        //then
        assertThat(employeeDb).isNotNull();


}
}