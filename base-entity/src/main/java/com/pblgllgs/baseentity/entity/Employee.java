package com.pblgllgs.baseentity.entity;

import jakarta.persistence.*;

@Entity
public class Employee extends BaseEntity {

    private String firstName;
    private String lastName;

    @ManyToOne
    @JoinColumn(
            name = "department_id",
            foreignKey = @ForeignKey(name = "department_employee_FK")
    )
    private Department department;

    // Constructors, getters, setters, other fields...
}