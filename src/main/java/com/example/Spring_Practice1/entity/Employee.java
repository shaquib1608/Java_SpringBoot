package com.example.Spring_Practice1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;

@Entity
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String address;
    private int salary;

    public Employee() {}

    public Employee(String address, String name, int salary) {
        this.address = address;
        this.name = name;
        this.salary = salary;
    }

    // Getters & Setters
}