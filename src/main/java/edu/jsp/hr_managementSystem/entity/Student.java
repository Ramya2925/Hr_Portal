package edu.jsp.hr_managementSystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	private long contact;
	private String email;
	private String degree;
	private String masters;
	private Double tenth_percentage;
	private Double twelth_percentage;
	private Double degree_percentage;
	private Double masters_percentage;
	private String yop;

	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public String getMasters() {
		return masters;
	}
	public void setMasters(String masters) {
		this.masters = masters;
	}
	public Double getTenth_percentage() {
		return tenth_percentage;
	}
	public void setTenth_percentage(Double tenth_percentage) {
		this.tenth_percentage = tenth_percentage;
	}
	public Double getTwelth_percentage() {
		return twelth_percentage;
	}
	public void setTwelth_percentage(Double twelth_percentage) {
		this.twelth_percentage = twelth_percentage;
	}
	public Double getDegree_percentage() {
		return degree_percentage;
	}
	public void setDegree_percentage(Double degree_percentage) {
		this.degree_percentage = degree_percentage;
	}
	public Double getMasters_percentage() {
		return masters_percentage;
	}
	public void setMasters_percentage(Double masters_percentage) {
		this.masters_percentage = masters_percentage;
	}
	public String getYop() {
		return yop;
	}
	public void setYop(String yop) {
		this.yop = yop;
	}
	
}
	
	
	
	

