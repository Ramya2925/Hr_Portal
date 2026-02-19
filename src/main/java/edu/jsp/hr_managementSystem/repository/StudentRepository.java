package edu.jsp.hr_managementSystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.jsp.hr_managementSystem.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{
	
	Optional<Student> findByContact(long contact);
	Optional<Student> findByEmail(String email);
}
