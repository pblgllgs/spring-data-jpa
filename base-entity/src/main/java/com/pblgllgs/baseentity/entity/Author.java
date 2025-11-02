package com.pblgllgs.baseentity.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Author extends BaseEntity {
    private String name;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books;

    // Constructors, getters, setters, other fields...
}