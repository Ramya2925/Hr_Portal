package edu.jsp.hr_managementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jsp.hr_managementSystem.entity.Student;
import edu.jsp.hr_managementSystem.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	private StudentRepository repo;
	public Student createStudent(Student s)
	{
		return repo.save(s);
	}
	public Student getById(long id)
	{
		Optional<Student>o=repo.findById(id);
		if(o.isPresent())
		{
			return o.get();
		}
		return null;
	}
	public Student getByEmail(String email)
	{
		Optional<Student>o=repo.findByEmail(email);
		if(o.isPresent())
		{
			return o.get();
		}
		return null;
	}
	public Student getByContact(long contact)
	{
		Optional<Student>o=repo.findByContact(contact);
		return o.isPresent()?o.get():null;
	}

	public List<Student> getAll(){
		return repo.findAll();
	}
	
	public String delete(long id)
	{
		Optional<Student>o=repo.findById(id);
		if(o.isPresent())
		{
			repo.deleteById(id);
			return "Data Deleted";
		}
		return "Id not Found";
	}
}
