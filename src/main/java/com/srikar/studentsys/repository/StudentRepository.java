package com.srikar.studentsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srikar.studentsys.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
}
