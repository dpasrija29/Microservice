package com.deepanshu.springboottestingdemo.repository;

import com.deepanshu.springboottestingdemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

//    @Before
//    public void setup (){
//
//    }

    Optional<Employee> findByEmail (String email);

    @Query("select e from Employee e where e.firstName=?1 and e.lastName=?2")  //custom method using JPQL
    Employee findByFirstNameAndLastName(String firstName, String lastName);

    @Query("select e from Employee e where e.firstName=:firstName and e.lastName=:lastName")  //custom method using JPQL
    Employee findByFirstNameAndLastNameWithParamsName(@Param("firstName") String firstName,
                                                      @Param("lastName") String lastName);

    @Query(value = "select e from Employee e where e.firstName=:firstName and e.lastName=:lastName",
            nativeQuery = true)  //custom method using JPQL
    Employee findByFirstNameAndLastNameWithNativeQuery(@Param("firstName") String firstName,
                                                       @Param("lastName") String lastName);
}