package com.js.database.naveen_database.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.js.database.naveen_database.Entity.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor,Long>{
    Doctor findByEmail(String email);
}
