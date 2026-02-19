package edu.jsp.hr_managementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.hr_managementSystem.entity.Requirement;
import edu.jsp.hr_managementSystem.service.RequirementService;

@RestController
@RequestMapping("/api/requirement")
public class RequirementController {
	@Autowired
	private RequirementService requirementservice;
	@PostMapping("/add")
	public Requirement addRequirement(@RequestBody Requirement r)
	{
		return requirementservice.addRequirement(r);
	}
	@GetMapping("/fetchById")
	public Requirement getById(@RequestParam Long id)
	{
		return requirementservice.getById(id);
	}
	@GetMapping("/fetchByBranchDealCode")
	public Requirement getByBranchDealCode(@RequestParam String branchDealCode)
	{
		return requirementservice.getByBranchDealCode(branchDealCode);
	}
	@GetMapping("/fetchByCompanyName")
	public Requirement getBycompanyName(@RequestParam String companyName)
	{
		return requirementservice.getByBranchDealCode(companyName);
	}
	@GetMapping("/fetchAll")
	public List<Requirement> getAll()
	{
		return requirementservice.getAll();
	}
	@DeleteMapping("/delete/{id}")
	public String deleteById(@PathVariable Long id)
	{
		return requirementservice.delete(id);
	}
	@PutMapping("/update/{id}")
	public String update(@PathVariable Long id,@RequestBody Requirement r)
	{
		return requirementservice.update(id, r);
	}
}
