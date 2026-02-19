package edu.jsp.hr_managementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.hr_managementSystem.entity.Student;
import edu.jsp.hr_managementSystem.service.Requirement_Student_Service;

@RestController
@RequestMapping("api/requirement_student/")
public class Requirement_Student_Controller {
	@Autowired
	private Requirement_Student_Service service;
	
	
	@PostMapping("add/{r_id}/{sid}")
	public String Save(@PathVariable long r_id,@PathVariable long sid) {
		return service.mapStudent(r_id, sid);
	}
	@DeleteMapping("delete")
	public String deleteStudent(@RequestParam long r_id,@RequestParam long sid)
	{
		return service.deleteStudent(r_id, sid);
	}
	@GetMapping("fetchStudentByRequirement")
	public List<Student> fetchStudentByReq(@RequestParam long r_id)
	{
		return service.fetchStudentByReq(r_id);
	}
	
}
