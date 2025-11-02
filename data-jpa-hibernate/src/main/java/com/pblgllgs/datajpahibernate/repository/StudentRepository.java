package com.pblgllgs.datajpahibernate.repository;

import com.pblgllgs.datajpahibernate.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
