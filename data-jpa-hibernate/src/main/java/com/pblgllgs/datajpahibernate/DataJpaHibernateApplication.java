package com.pblgllgs.datajpahibernate;

import com.github.javafaker.Faker;
import com.pblgllgs.datajpahibernate.entity.Student;
import com.pblgllgs.datajpahibernate.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class DataJpaHibernateApplication {


    public static void main(String[] args) {
        SpringApplication.run(DataJpaHibernateApplication.class, args);
    }

//    @Bean
//    CommandLineRunner commandLineRunner(StudentRepository studentRepository) {
//        return args -> {
//
//            Faker faker = new Faker();
//            for (int i = 0; i < 20; i++) {
//                Student student = new Student(
//                        faker.name().firstName(),
//                        faker.random().hex()
//                );
//                studentRepository.save(student);
//            }
//            studentRepository.deleteById(5L);
//        };
//    }

}
