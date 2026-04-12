package com.example.Spring_Practice1.dto;

public class EmployeeDto {

    private String name;
    private String address;
    private int salary;


    public EmployeeDto() {}

    public EmployeeDto(String address, String name, int salary) {
        this.address = address;
        this.name = name;
        this.salary = salary;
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
