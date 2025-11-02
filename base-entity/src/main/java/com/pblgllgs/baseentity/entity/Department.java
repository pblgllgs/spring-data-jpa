package com.pblgllgs.baseentity.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Department extends BaseEntity {

    private String name;

    @OneToMany(mappedBy = "department")
    private List<Employee> employees;

    // Constructors, getters, setters, other fields...
}
