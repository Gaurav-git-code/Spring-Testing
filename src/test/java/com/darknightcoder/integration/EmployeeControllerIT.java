package com.darknightcoder.integration;

import com.darknightcoder.entity.Employee;
import com.darknightcoder.repository.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class EmployeeControllerIT extends AbstractionBasedTestContainer{


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp(){
        employeeRepository.deleteAll();
    }

    //Junit test case for Create employee
    @Test
    public void givenEmployeeObject_whenCreateEmployee_thenReturnEmployee() throws Exception {
        //given - precondition or setup
        Employee employee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();


        //when -action or behaviour which we are going to test
        ResultActions response = mockMvc.perform(
                post("/api/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee))
        );

        //then - verify the output
        response
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.firstName",
                        CoreMatchers.is(employee.getFirstName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.lastName",
                        CoreMatchers.is(employee.getLastName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email",
                        CoreMatchers.is(employee.getEmail())));
    }


    //Junit test case for get all employee
    @Test
    public void givenListOfEmployee_whenGetAllEmployee_thenReturnEmployeeList() throws Exception {
        //given - precondition or setup
        List<Employee> employeeList = new ArrayList<>();
        Employee employee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
        Employee employee1 = Employee.builder()
                .firstName("John")
                .lastName("Cena")
                .email("cena@gmail.com")
                .build();
        employeeList.add(employee);
        employeeList.add(employee1);
        employeeRepository.saveAll(employeeList);


        //when -action or behaviour which we are going to test
        ResultActions response =mockMvc.perform(get("/api/employee"));

        //then - verify the output
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.size()",
                        CoreMatchers.is(employeeList.size())));

    }

    //Junit test case for get Employee by id positive scenario
    @Test
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployeeObject() throws Exception {
        //given - precondition or setup
        Employee employee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();

        //when -action or behaviour which we are going to test
        employeeRepository.save(employee);
        //then - verify the output
        ResultActions response = mockMvc.perform(get("/api/employee/{id}",employee.getId())
                .contentType(MediaType.APPLICATION_JSON));
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.firstName",
                        CoreMatchers.is(employee.getFirstName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.lastName",
                        CoreMatchers.is(employee.getLastName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email",
                        CoreMatchers.is(employee.getEmail())));
    }
    //Junit test case for get Employee by id negative scenario
    @Test
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployeeEmptyObject() throws Exception {
        //given - precondition or setup
        long employeeId = 15L;
        Employee employee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();

        //when -action or behaviour which we are going to test
        employeeRepository.save(employee);
        //then - verify the output
        ResultActions response = mockMvc.perform(get("/api/employee/{id}",employeeId)
                .contentType(MediaType.APPLICATION_JSON));
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    //Junit test case for update Employee - positive scenario
    @Test
    public void givenEmployeeObjectAndEmployeeId_whenUpdateEmployee_thenReturnUpdatedEmployee() throws Exception {
        //given - precondition or setup
        Employee savedEmployee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
        Employee updatedEmployee = Employee.builder()
                .firstName("John")
                .lastName("Cena")
                .email("cena@gmail.com")
                .build();

        employeeRepository.save(savedEmployee);

        ResultActions response = mockMvc.perform(put("/api/employee/{id}",savedEmployee.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedEmployee)));

        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.firstName",CoreMatchers.is(updatedEmployee.getFirstName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.lastName",CoreMatchers.is(updatedEmployee.getLastName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email",CoreMatchers.is(updatedEmployee.getEmail())));
    }

    //Junit test case for update Employee -negative scenario
    @Test
    public void givenEmployeeObjectAndEmployeeId_whenUpdateEmployee_thenReturnNotFound() throws Exception {
        //given - precondition or setup
        long employeeId = 1L;
        Employee savedEmployee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
        Employee updatedEmployee = Employee.builder()
                .firstName("John")
                .lastName("Cena")
                .email("cena@gmail.com")
                .build();

        employeeRepository.save(savedEmployee);

        ResultActions response = mockMvc.perform(put("/api/employee/{id}",employeeId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedEmployee)));

        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());

    }

    //Junit test case for Delete the Employee
    @Test
    public void givenEmployeeID_whenDeleteEmployee_thenReturnDeletedSuccessfully() throws Exception {
        //given - precondition or setup
        Employee employee = Employee.builder()
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
        employeeRepository.save(employee);

        //when -action or behaviour which we are going to test
        ResultActions response = mockMvc.perform(delete("/api/employee/{id}",employee.getId()));

        //then - verify the output
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

}
