package com.js.database.naveen_database.Dto;

public class DoctorDto {
	private Long id;
	private String firstname;
	private String specialization;
	private String qualification;
	private String gender;

	public DoctorDto() {
		
	}
	public DoctorDto(Long id, String firstname, String specialization, String qualification, String gender) {
		this.id = id;
		this.firstname = firstname;
		this.specialization = specialization;
		this.qualification = qualification;
		this.gender = gender;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getSpecialization() {
		return specialization;
	}
	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	

}
