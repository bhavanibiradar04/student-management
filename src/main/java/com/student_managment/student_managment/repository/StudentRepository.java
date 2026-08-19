package com.student_managment.student_managment.repository;

import com.student_managment.student_managment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
