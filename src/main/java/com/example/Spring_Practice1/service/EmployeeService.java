package com.example.Spring_Practice1.service;

import com.example.Spring_Practice1.dto.EmployeeDto;

import java.util.List;
import java.util.Map;

public interface EmployeeService {

    List<EmployeeDto>getEmployees();
    EmployeeDto findEmployeeById(Long id);
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    String deleteEmployee(Long id);

    EmployeeDto updatePartialEmployee(Long id, Map<String,Object> update);
}
