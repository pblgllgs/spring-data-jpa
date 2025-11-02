package com.pblgllgs.baseentity.repository;

import com.pblgllgs.baseentity.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
