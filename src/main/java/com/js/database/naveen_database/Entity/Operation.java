package com.js.database.naveen_database.Entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Operation {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long operationid;
	
	private String operationname;
	private LocalDate dateTime;
	private String patientname;
	private String notes;
	
	
	@ManyToOne
	@JoinColumn(name="doctor_id")
	private Doctor doctor;
	
	public Operation() {
		
	}

	

	public Long getOperationid() {
		return operationid;
	}



	public void setOperationid(Long operationid) {
		this.operationid = operationid;
	}



	public String getOperationname() {
		return operationname;
	}

	public void setOperationname(String operationname) {
		this.operationname = operationname;
	}

	public LocalDate getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDate dateTime) {
		this.dateTime = dateTime;
	}

	public String getPatientname() {
		return patientname;
	}

	public void setPatientname(String patientname) {
		this.patientname = patientname;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	

}
