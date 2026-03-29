package com.darknightcoder.controller;

import com.darknightcoder.entity.Employee;
import com.darknightcoder.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@WebMvcTest
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    //Junit test case for
    @Test
    public void givenEmployeeObject_whenCreateEmployee_thenReturnEmployee() throws Exception {
        //given - precondition or setup
        Employee employee = Employee.builder()
                .id(1L)
                        .firstName("Gaurav")
                                .lastName("Suman")
                                        .email("gaurav@gmail.com")
                                                .build();
        BDDMockito.given(employeeService.createEmployee(any(Employee.class)))
                .willAnswer((invocation) -> invocation.getArgument(0));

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

    //Junit test case for
    @Test
    public void givenListOfEmployee_whenGetAllEmployee_thenReturnEmployeeList() throws Exception {
        //given - precondition or setup
        List<Employee> employeeList = new ArrayList<>();
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();
        Employee employee1 = Employee.builder()
                .id(2L)
                .firstName("John")
                .lastName("Cena")
                .email("cena@gmail.com")
                .build();
        employeeList.add(employee);
        employeeList.add(employee1);
        BDDMockito.given(employeeService.getAllEmployee()).willReturn(employeeList);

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
                .id(1L)
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();

        //when -action or behaviour which we are going to test
        BDDMockito.given(employeeService.getEmployeeById(employee.getId())).willReturn(Optional.of(employee));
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
        long employeeId = 1L;
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Gaurav")
                .lastName("Suman")
                .email("gaurav@gmail.com")
                .build();

        //when -action or behaviour which we are going to test
        BDDMockito.given(employeeService.getEmployeeById(employee.getId())).willReturn(Optional.empty());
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

        BDDMockito.given(employeeService.getEmployeeById(savedEmployee.getId())).willReturn(Optional.of(savedEmployee));
        BDDMockito.given(employeeService.updateEmployee(any(Employee.class)))
                .willAnswer((
                        invocationOnMock -> invocationOnMock.getArgument(0)
                ));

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

        BDDMockito.given(employeeService.getEmployeeById(savedEmployee.getId())).willReturn(Optional.empty());
        BDDMockito.given(employeeService.updateEmployee(any(Employee.class)))
                .willAnswer((
                        invocationOnMock -> invocationOnMock.getArgument(0)
                ));

        ResultActions response = mockMvc.perform(put("/api/employee/{id}",savedEmployee.getId())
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
        BDDMockito.willDoNothing().given(employeeService).deleteEmployee(employee.getId());

        //when -action or behaviour which we are going to test
        ResultActions response = mockMvc.perform(delete("/api/employee/{id}",employee.getId()));

        //then - verify the output
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
