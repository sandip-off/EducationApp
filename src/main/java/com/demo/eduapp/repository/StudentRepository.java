package com.demo.eduapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.demo.eduapp.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
/*JpaRepository<Student, Long> gives us all CRUD operations (save, findAll, delete, etc.) without writing any SQL.

@Repository marks it as a Spring-managed bean.*/