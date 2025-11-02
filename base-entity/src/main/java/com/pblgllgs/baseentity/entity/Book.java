package com.pblgllgs.baseentity.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Book extends BaseEntity {
    private String title;

    @ManyToOne
    @JoinColumn(
            name = "author_id",
            foreignKey = @ForeignKey(name = "author_book_FK")
    )
    private Author author;

    // Constructors, getters, setters, other fields...
}