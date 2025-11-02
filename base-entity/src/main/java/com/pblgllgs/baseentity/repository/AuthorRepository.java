package com.pblgllgs.baseentity.repository;

import com.pblgllgs.baseentity.entity.Author;
import com.pblgllgs.baseentity.enums.AuthorProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query("SELECT a.name AS name, COUNT(b) AS bookCount FROM Author a JOIN a.books b GROUP BY a.name")
    List<AuthorProjection> findAuthorsWithBookCount();
}
