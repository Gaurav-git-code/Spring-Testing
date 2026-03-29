package com.darknightcoder.repository;


import com.darknightcoder.entity.Employee;
import com.darknightcoder.integration.AbstractionBasedTestContainer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class EmployeeRepositoryITest extends AbstractionBasedTestContainer {

    @Autowired
    EmployeeRepository employeeRepository;

    private Employee employee;

    @BeforeEach
    public void setUpEmployeeObject(){
        employeeRepository.deleteAll();
        this.employee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
    }

    @Test
    @DisplayName("save employee object Test")
    public void giveEmployeeObject_whenSaved_thenReturnSavedEmployee(){
        //Given - EmployeeObject
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@darknightcoder.com")
//                .build();

        //When
        Employee savedEmployee = employeeRepository.save(employee);
        //Then
        assertThat(savedEmployee).isNotNull();
        assertThat(savedEmployee.getId()).isGreaterThan(0);

    }

    @Test
    @DisplayName("Fetch all employee Test")
    public void giveEmployeeList_whenFetchAll_thenReturnAllEmployee(){
        //Given
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        Employee employee1 = Employee.builder()
                .firstName("John")
                .lastName("cena")
                .email("cena@gmail.com")
                .build();

        employeeRepository.save(employee);
        employeeRepository.save(employee1);
        //When
        List<Employee> employeeList = employeeRepository.findAll();
        //then
        assertThat(employeeList).isNotNull();
        assertThat(employeeList.size()).isEqualTo(2);

    }

    //Junit test case for get employee by id
    @Test
    @DisplayName("fetch employee with Id Test")
    public void givenEmployeeId_whenFindById_thenReturnEmployeeObject(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when -action or behaviour which we are going to test
        Employee fetchedEmployee = employeeRepository.findById(employee.getId()).orElse(null);
        //then - verify the output
        assertThat(fetchedEmployee).isNotNull();
    }

    //Junit test case for get Employee by Email
    @Test
    @DisplayName("test case for get Employee by Email")
    public void givenEmployeeEmail_whenFindByEmail_thenReturnEmployeeObject(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);

        //when -action or behaviour which we are going to test
        Employee fetchedEmployeeFromEmail =
                employeeRepository.findByEmail(employee.getEmail()).orElse(null);
        //then - verify the output
        assertThat(fetchedEmployeeFromEmail).isNotNull();
        assertThat(fetchedEmployeeFromEmail.getEmail()).isEqualTo("gaurav@gmail.com");
    }

    //Junit test case for update employee
    @Test
    @DisplayName("test case for update employee")
    public void givenEmployee_whenUpdated_thenReturnUpdatedEmployee(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);

        //when -action or behaviour which we are going to test
        Employee savedEmployee = employeeRepository.findById(employee.getId()).orElse(null);
        savedEmployee.setFirstName("john");
        savedEmployee.setLastName("cena");
        Employee updatedEmployee = employeeRepository.save(savedEmployee);

        //then - verify the output
        assertThat(updatedEmployee).isNotNull();
        assertThat(updatedEmployee.getFirstName()).isEqualTo("john");
        assertThat(updatedEmployee.getLastName()).isEqualTo("cena");
    }

    //Junit test case for deleting employee
    @Test
    @DisplayName("test delete employee test")
    public void givenEmployeeObject_whenDelete_thenReturnNull(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);

        //when -action or behaviour which we are going to test
        employeeRepository.delete(employee);
        Optional<Employee> deletedEmployee = employeeRepository.findById(employee.getId());
        //then - verify the output
        assertThat(deletedEmployee).isEmpty();
    }

    //Junit test case for get Employee with JPQL index param
    @Test
    @DisplayName("Test case for finding employee with JPQL index")
    public void givenEmployeeObject_whenFindByJPQL_thenReturnEmployeeObject(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when -action or behaviour which we are going to test
        Employee fetchedEmployee =employeeRepository.findByJPQL(employee.getFirstName(),employee.getLastName());

        //then - verify the output
        assertThat(fetchedEmployee).isNotNull();
    }

    //Junit test case for find Employee with JPQLNamed Parameter
    @Test
    @DisplayName("Test case for finding employee with JPQL Named Param")
    public void givenEmployeeObject_whenFindByJPQLNamed_thenReturnEmployeeObject(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when -action or behaviour which we are going to test
        Employee fetchedEmployee =employeeRepository.findByJPQLNamedParam(employee.getFirstName(),employee.getLastName());

        //then - verify the output
        assertThat(fetchedEmployee).isNotNull();
    }

    //Junit test case for find Employee with Native Sql with index params
    @Test
    @DisplayName("Test case for finding employee with Native Query Index Param")
    public void givenEmployeeObject_whenFindByNativeSql_thenReturnEmployeeObject(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when -action or behaviour which we are going to test
        Employee fetchedEmployee =employeeRepository.findByNativeSql(employee.getFirstName(),employee.getLastName());

        //then - verify the output
        assertThat(fetchedEmployee).isNotNull();
    }

    //Junit test case for find Employee with Native Sql with Named params
    @Test
    @DisplayName("Test case for finding employee with Native Query Named Param")
    public void givenEmployeeObject_whenFindByNativeSqlNamedParam_thenReturnEmployeeObject(){
        //given - precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Gaurav")
//                .lastName("Suman")
//                .email("gaurav@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when -action or behaviour which we are going to test
        Employee fetchedEmployee =employeeRepository.findByNativeSqlNamedParam(employee.getFirstName(),employee.getLastName());

        //then - verify the output
        assertThat(fetchedEmployee).isNotNull();
    }

}
