package edu.jsp.hr_managementSystem.repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import edu.jsp.hr_managementSystem.entity.Requirement_Student;

public interface Requirement_Student_Repository extends JpaRepository<Requirement_Student, Long>{
	 @Query(value="select rs from Requirement_Student rs where rs.requirement.id=?1 and rs.student.id=?2")
	Optional<Requirement_Student> fetchRequirement_Student(long r_id,long sid);
	
	List<Requirement_Student> findByRequirementId(Long id);
	
}
