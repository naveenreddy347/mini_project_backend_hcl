package com.js.database.naveen_database.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.js.database.naveen_database.Dto.DoctorDto;
import com.js.database.naveen_database.Entity.Doctor;
import com.js.database.naveen_database.Exception.ResourceNotFoundException;
import com.js.database.naveen_database.Repository.DoctorRepo;

@Service
public class DoctorService {
	
	
	@Autowired
	private DoctorRepo doctorRepo;
	
	
	public Doctor covertToEntity(DoctorDto dto) {
		Doctor doctor=new Doctor();
		doctor.setId(dto.getId());
		doctor.setFirstname(dto.getFirstname());
		doctor.setSpecialization(dto.getSpecialization());
		doctor.setQualification(dto.getQualification());
		doctor.setGender(dto.getGender());
		return doctor;
	}
	
	
	public DoctorDto convertToDTO(Doctor doctor) {
		return new DoctorDto(doctor.getId(),
				doctor.getFirstname(),
				doctor.getSpecialization(),
				doctor.getQualification(),
                doctor.getGender()
);
	}
	public List<DoctorDto> getAllDoctors(){
		return doctorRepo.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
	}

	public DoctorDto getDoctorById(Long id) {
	    return doctorRepo.findById(id)
	        .map(this::convertToDTO)
	        .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
	}


	 public String deletedoctor(Long id) {
		 doctorRepo.deleteById(id);
		 return "Doctor deleted successfully";
	 }
	 public List<Doctor> sortDoctorsByName(){
		 return doctorRepo.findAll(Sort.by("firstname"));
	 }
	 
	 
}
