package com.example.Spring_Practice1.controller;

import com.example.Spring_Practice1.dto.EmployeeDto;
import com.example.Spring_Practice1.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class Controller {

private final EmployeeService employeeService;


    @GetMapping
    public List<EmployeeDto> getEmployees(){

        return employeeService.getEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> findEmployeeById(@PathVariable Long id){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(employeeService.findEmployeeById(id));
    }


    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@Valid  @RequestBody EmployeeDto dto) {
        return new ResponseEntity<>(employeeService.createEmployee(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@Valid @PathVariable Long id,
                                                      @RequestBody EmployeeDto dto) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee( @PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDto> updatePartialEmployee(@PathVariable Long id,
                                                      @RequestBody Map<String ,Object> update) {
        return ResponseEntity.ok(employeeService.updatePartialEmployee(id, update));
    }

}
