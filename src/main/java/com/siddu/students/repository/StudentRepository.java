package com.siddu.students.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.siddu.students.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
