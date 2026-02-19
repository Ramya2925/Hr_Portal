package edu.jsp.hr_managementSystem.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jsp.hr_managementSystem.entity.Requirement;
import edu.jsp.hr_managementSystem.entity.Requirement_Student;
import edu.jsp.hr_managementSystem.entity.Student;
import edu.jsp.hr_managementSystem.repository.RequirementRepository;
import edu.jsp.hr_managementSystem.repository.Requirement_Student_Repository;
import edu.jsp.hr_managementSystem.repository.StudentRepository;

@Service
public class Requirement_Student_Service {
	@Autowired
	private Requirement_Student_Repository repo;
	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private RequirementRepository requirementRepository;
	
	public String mapStudent(long r_id,long sid) {
		Optional<Student>os=studentRepository.findById(sid);
		Optional<Requirement>or=requirementRepository.findById(r_id);
		
		if(os.isPresent() && or.isPresent())
		{
			Requirement_Student rs=new Requirement_Student();
			rs.setRequirement(or.get());
			rs.setStudent(os.get());
			
			repo.save(rs);
			return "Students Mapped";
		}
		return "Data Not Matched";	
	}
	public String deleteStudent(long r_id,long sid)
	{
		Optional<Requirement_Student>o=repo.fetchRequirement_Student(r_id, sid);
		if (o.isPresent())
		{
			repo.delete(o.get());
			return "Student removed";
		}
		return "Data Not Found";
	}
	public List<Student> fetchStudentByReq(long r_id)
	{
		List<Requirement_Student>list=repo.findByRequirementId(r_id);
		List<Student> students=new ArrayList<Student>();
		
		for(Requirement_Student rs:list)
		{
			students.add(rs.getStudent());
		}
		return students;		
	}
}
