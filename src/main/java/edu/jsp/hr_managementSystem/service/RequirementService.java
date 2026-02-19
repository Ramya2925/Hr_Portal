package edu.jsp.hr_managementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jsp.hr_managementSystem.entity.Requirement;
import edu.jsp.hr_managementSystem.repository.RequirementRepository;

@Service
public class RequirementService {
	@Autowired
	private RequirementRepository requirementRepository;
	public Requirement addRequirement(Requirement r)
	{
		return requirementRepository.save(r);
	}
	public Requirement getById(long id)
	{
		Optional<Requirement>o=requirementRepository.findById(id);
		if(o.isPresent())
		{
			return o.get();
		}
		return null;
	}
	public Requirement getByBranchDealCode(String branchDealCode)
	{
		Optional<Requirement>o=requirementRepository.findByBranchDealCode(branchDealCode);
		if(o.isPresent())
		{
			return o.get();
		}
		return null;
	}
	public Requirement getByCompanyName(String companyName)
	{
		Optional<Requirement>o=requirementRepository.findBycompanyName(companyName);
		if(o.isPresent())
		{
			return o.get();
		}
		return null;
	}


	public List<Requirement> getAll()
   {
		return requirementRepository.findAll();
   }
	public String delete(Long id)
	{
		Optional<Requirement>o=requirementRepository.findById(id);
		if(o.isPresent())
		{
			requirementRepository.deleteById(id);
			return "Data Deleted";
		}
		return "Id not Found";
		
	}
public String update(Long id,Requirement r) {
		
		Optional<Requirement>o=requirementRepository.findById(id);
		if(o.isPresent()) {
			Requirement req= o.get();
			    req.setBranchDealCode(r.getBranchDealCode());
			    req.setCompanyName(r.getCompanyName());
			    req.setJobTitle(r.getJobTitle());
			    req.setDesignation(r.getDesignation());
			    req.setJobLocation(r.getJobLocation());
			    req.setSkillsRequired(r.getSkillsRequired());
			    req.setInterviewDate(r.getInterviewDate());
			    req.setQualificationType(r.getQualificationType());
			    req.setGenderSpecification(r.getGenderSpecification());
			
			requirementRepository.save(req);
			return "Data Updated";	
		}
		return "Data Not Found";	
	}
	

}