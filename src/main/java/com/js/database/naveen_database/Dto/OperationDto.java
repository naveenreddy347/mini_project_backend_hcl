package com.js.database.naveen_database.Dto;

import java.time.LocalDate;
import com.js.database.naveen_database.Entity.*;

public class OperationDto {
	private Long operationid;
	private String operationname;
	private String patientname;
	private String notes;
	private Long doctorId;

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
	public Long getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(Long doctorId) {
		this.doctorId = doctorId;
	}
	public OperationDto( Long operationid,String operationname, String patientname, String notes, Long doctorId) {
		this.operationid=operationid;
		this.operationname = operationname;
		this.patientname = patientname;
		this.notes = notes;
		this.doctorId = doctorId;
	}
}
