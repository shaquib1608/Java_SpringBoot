package com.example.Spring_Practice1.service.impl;

import com.example.Spring_Practice1.dto.EmployeeDto;
import com.example.Spring_Practice1.entity.Employee;
import com.example.Spring_Practice1.repository.EmployeeRepo;
import com.example.Spring_Practice1.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmployeeImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;
    private  final ModelMapper modelMapper;

    @Override
    public List<EmployeeDto> getEmployees() {

        List<Employee> emp = employeeRepo.findAll();

        List<EmployeeDto> employeeDtos = emp
                .stream()
                .map(employee -> new EmployeeDto(   // ✅ correct lambda
                        employee.getId(),
                        employee.getName(),
                        employee.getSalary(),
                        employee.getAddress()
                ))
                .toList();

        return employeeDtos;
    }

    @Override
    public EmployeeDto findEmployeeById(Long id) {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        EmployeeDto employeeDto=modelMapper.map(employee,EmployeeDto.class);

        return employeeDto;
    }

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {

        Employee employee = new Employee();
        employee.setName(employeeDto.getName());
        employee.setAddress(employeeDto.getAddress());
        employee.setSalary(employeeDto.getSalary());

        Employee saved = employeeRepo.save(employee);

        return new EmployeeDto(
                saved.getId(),
                saved.getName(),
                saved.getSalary(),
                saved.getAddress()
        );
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        employee.setName(employeeDto.getName());
        employee.setAddress(employeeDto.getAddress());
        employee.setSalary(employeeDto.getSalary());

        Employee updated = employeeRepo.save(employee);

        return new EmployeeDto(
                updated.getId(),
                updated.getName(),
                updated.getSalary(),
                updated.getAddress()
        );
    }

    @Override
    public String deleteEmployee(Long id) {
        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        employeeRepo.delete(employee);

        return "Employee deleted successfully with id: " + id;
    }

    @Override
    public EmployeeDto updatePartialEmployee(Long id, Map<String, Object> updates) {

        Employee employee = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        updates.forEach((String key, Object value) -> {
            switch (key) {
                case "name":
                    employee.setName((String) value);
                    break;

                case "salary":
                    employee.setSalary((int) Double.parseDouble(value.toString()));
                    break;

                case "address":
                    employee.setAddress((String) value);
                    break;

                default:
                    throw new RuntimeException("Field " + key + " not found");
            }
        });

        Employee updatedEmployee = employeeRepo.save(employee);

        return modelMapper.map(updatedEmployee,EmployeeDto.class );
    }


}