package com.js.database.naveen_database.Controller;

import java.util.List;

import java.util.Map;

import org.springdoc.api.OpenApiResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.js.database.naveen_database.Dto.DoctorDto;
import com.js.database.naveen_database.Entity.Doctor;
import com.js.database.naveen_database.Exception.ResourceNotFoundException;
import com.js.database.naveen_database.Repository.DoctorRepo;
import com.js.database.naveen_database.Service.DoctorService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	@Autowired 
	private DoctorRepo doctorRepo;
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody Map<String,String> credentials){
		String email=credentials.get("email");
		String password=credentials.get("password");
		Doctor doctor=doctorRepo.findByEmail(email);
		if(doctor!=null && doctor.getPassword().equals(password)) {
			return ResponseEntity.ok(doctor);
		}
		else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid name or password");
		}
	}

	@GetMapping("/doctors")
	@ResponseStatus(HttpStatus.OK)
	public List<DoctorDto> getalldoctors(){
		return doctorService.getAllDoctors();	
		}
	@GetMapping("/doctor/{id}")
	public ResponseEntity<DoctorDto> getDoctorById(@PathVariable Long id) {
	    DoctorDto saved = doctorService.getDoctorById(id);
	    return ResponseEntity.ok(saved);
	}
     @GetMapping("/sort")
     @ResponseStatus(HttpStatus.OK)
     public List<Doctor> getsorted(){
    	 return doctorService.sortDoctorsByName();
     }   
     @PostMapping("/adddoctor")
     public Doctor createDoctor(@RequestBody Doctor doctor) {
    	 return doctorRepo.save(doctor);
     }
          
     @DeleteMapping("/deletedoctor/{id}")
     public ResponseEntity<String> deleteDoctor(@PathVariable Long id) {
         if (doctorRepo.existsById(id)) {
             doctorRepo.deleteById(id);
             return ResponseEntity.ok("Doctor deleted");
         }
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor not found");
     }

     
     @PutMapping("/{id}")
     public ResponseEntity<Doctor> updatedoctor(@PathVariable Long id,@RequestBody Doctor doctor) {
    	 Doctor existingDoctor = doctorRepo.findById(id)
    			    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));

    	 Doctor updatedDoctor=doctorRepo.save(doctor);
    	 return ResponseEntity.ok(updatedDoctor);
    	 
     }
}

