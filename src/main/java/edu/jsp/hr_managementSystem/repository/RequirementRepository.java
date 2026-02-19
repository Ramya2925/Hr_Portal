package edu.jsp.hr_managementSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.jsp.hr_managementSystem.entity.Requirement;

@Repository
public interface RequirementRepository extends JpaRepository<Requirement, Long>{
	
	Optional<Requirement> findByBranchDealCode(String branchDealCode);
	Optional<Requirement> findBycompanyName(String companyName);
}
