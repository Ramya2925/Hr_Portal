package edu.jsp.hr_managementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.hr_managementSystem.entity.Student;
import edu.jsp.hr_managementSystem.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {
	@Autowired
	private StudentService service;
	@PostMapping("/save")
	public Student save(@RequestBody Student s)
	{
		return service.createStudent(s);
	}
	@GetMapping("/getbyid/{id}")
	public Student getById(@PathVariable long id)
	{
		return service.getById(id);
	}
	@GetMapping("/getbycontact/{contact}")
	public Student getByContact(@PathVariable long contact)
	{
		return service.getByContact(contact);
	} 
	@GetMapping("/getbyemail/{email}")
	public Student getByEmail(@PathVariable String  email)
	{
		return service.getByEmail(email);
	} 
	@GetMapping("/getAll")
	public List<Student> getAll(){
		return service.getAll();
	}
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable long id)
	{
		return service.delete(id);
	}

}
