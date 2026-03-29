package com.darknightcoder.service;

import com.darknightcoder.entity.Employee;
import com.darknightcoder.exceptions.ResourceNotFoundException;
import com.darknightcoder.repository.EmployeeRepository;
import com.darknightcoder.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;
    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;

    @BeforeEach
    public void setUpForEmployeeService(){
        //employeeRepository = Mockito.mock(EmployeeRepository.class);
        //employeeService = new EmployeeServiceImpl(employeeRepository);

        this.employee = Employee.builder()
                .id(1l)
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
    }

    //Junit test case for testing create employee
    @Test
    @DisplayName("Junit test case for testing create employee")
    public void givenEmployeeObject_whenSaved_thenReturnEmployeeObject(){
        //given - precondition or setup
        given(employeeRepository.findByEmail(employee.getEmail())).willReturn(Optional.empty());
        given(employeeRepository.save(employee)).willReturn(employee);

        //when -action or behaviour which we are going to test
        Employee savedEmployee = employeeService.createEmployee(employee);

        //then - verify the output
        assertThat(savedEmployee).isNotNull();
    }

    //Junit test case for create employee throws exception
    @Test
    @DisplayName("Junit test case for create employee throws exception")
    public void givenEmployeeEmail_whenCreateEmployee_thenReturnCustomException(){
        //given - precondition or setup
        given(employeeRepository.findByEmail(employee.getEmail())).
                willReturn(Optional.<Employee>of(employee));

        //when -action or behaviour which we are going to test
        Assertions.assertThrows(ResourceNotFoundException.class,
                () -> employeeService.createEmployee(employee));
        //then - verify the output
        verify(employeeRepository,never()).save(any(Employee.class));
    }

    //Junit test case for get all employee
    @Test
    @DisplayName("Junit test case for get all employee")
    public void givenList_whenGetAllEmployee_thenReturnAllEmployee(){
        //given - precondition or setup
        Employee employee1 = Employee.builder()
                                .id(2L)
                                    .firstName("John")
                                        .lastName("cena")
                                                .email("cena@gmail.com")
                                                        .build();

        given(employeeRepository.findAll()).willReturn(List.of(employee,employee1));
        //when -action or behaviour which we are going to test
        List<Employee> listOfEmployee = employeeService.getAllEmployee();
        //then - verify the output
        assertThat(listOfEmployee).isNotNull();
        assertThat(listOfEmployee.size()).isEqualTo(2);
    }
    //Junit test case for get all employee
    @Test
    @DisplayName("Junit test case for get all employee with Empty List")
    public void givenEmptyList_whenGetAllEmployee_thenReturnNoEmployee(){
        //given - precondition or setup

        given(employeeRepository.findAll()).willReturn(Collections.emptyList());
        //when -action or behaviour which we are going to test
        List<Employee> listOfEmployee = employeeService.getAllEmployee();
        //then - verify the output
        assertThat(listOfEmployee).isEmpty();

    }

    //Junit test case for get employee by id
    @Test
    @DisplayName("Junit test case for get employee by id")
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployee(){
        //given - precondition or setup
        given(employeeRepository.findById(employee.getId())).willReturn(Optional.of(employee));

        //when -action or behaviour which we are going to test
        Optional<Employee> fetchedEmployee = employeeService.getEmployeeById(employee.getId());

        //then - verify the output
        assertThat(fetchedEmployee).isNotNull();
    }

    //Junit test case for update employee
    @Test
    @DisplayName("Junit test case for update employee")
    public void givenEmployeeObject_whenUpdateEmployee_thenReturnUpdatedEmployee(){
        //given - precondition or setup
        employee.setFirstName("John");
        employee.setLastName("Cena");
        employee.setEmail("cena@gmail.com");
        given(employeeRepository.save(employee)).willReturn(employee);

        //when -action or behaviour which we are going to test
        Employee updatedEmployee = employeeService.updateEmployee(employee);
        //then - verify the output
        assertThat(updatedEmployee).isNotNull();
        assertThat(updatedEmployee.getFirstName()).isEqualTo("John");
        assertThat(updatedEmployee.getLastName()).isEqualTo("Cena");
        assertThat(updatedEmployee.getEmail()).isEqualTo("cena@gmail.com");
    }

    //Junit test case for delete employee by id
    @Test
    @DisplayName("Junit test case for delete employee by id")
    public void givenEmployeeId_whenDeleteEmployee_thenReturnNull(){
        //given - precondition or setup
        willDoNothing().given(employeeRepository).deleteById(employee.getId());
        //when -action or behaviour which we are going to test
        employeeService.deleteEmployee(employee.getId());
        //then - verify the output
        verify(employeeRepository,times(1)).deleteById(employee.getId());
    }
}
