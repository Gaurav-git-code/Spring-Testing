package com.darknightcoder.service.impl;

import com.darknightcoder.exceptions.ResourceNotFoundException;
import com.darknightcoder.entity.Employee;
import com.darknightcoder.repository.EmployeeRepository;
import com.darknightcoder.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        boolean isEmployeePresent = employeeRepository.findByEmail(employee.getEmail()).isPresent();
        if(isEmployeePresent){
            throw new ResourceNotFoundException("Employee with email"+ employee.getEmail() + "is already present");
        }
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(long id) {
        return employeeRepository.findById(id);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(long id) {
        employeeRepository.deleteById(id);
    }


}
