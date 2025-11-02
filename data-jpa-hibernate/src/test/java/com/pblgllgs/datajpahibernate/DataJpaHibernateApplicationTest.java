package com.pblgllgs.datajpahibernate;

import com.pblgllgs.datajpahibernate.entity.Student;
import com.pblgllgs.datajpahibernate.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DataJpaHibernateApplicationTest {

    @Autowired
    private StudentRepository studentRepository;

    Student student = new Student();

    @BeforeEach
    void init(){
        studentRepository.deleteAll();
        student = new Student("pblgllgs", "da65sd98ae3q2w4");
        studentRepository.save(student);
    }


    @Test
    void create() {
        assertNotNull(student.getId());
    }

    @Test
    void update() {
        student.setName("pablo");
        studentRepository.save(student);
        assertEquals(student.getName(),"pablo");
    }

    @Test
    void find() {
        Optional<Student> student1 = studentRepository.findById(student.getId());
        assertNotNull(student1);
    }

    @Test
    void delete() {
        studentRepository.deleteById(student.getId());
        assertFalse(studentRepository.existsById(student.getId()));
    }
}