package com.example.Spring_Practice1.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class EmployeeDto {

@NotNull
    private Long id;
@NotBlank
@Size(min=3,max =20,message = "Name should be lenght of 3 to 20")
    private String name;
    @NotBlank
    private String address;
    @Positive
    private int salary;

    public EmployeeDto() {}

    // ✅ Correct constructor (fix)
    public EmployeeDto(Long id, String name, int salary, String address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    // existing constructor (optional, you can keep or remove)
    public EmployeeDto(String address, String name, int salary) {
        this.address = address;
        this.name = name;
        this.salary = salary;
    }

    // getters & setters

    public Long getId() {   // ✅ you were missing this too
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}