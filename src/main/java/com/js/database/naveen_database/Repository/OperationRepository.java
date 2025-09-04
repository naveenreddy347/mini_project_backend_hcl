package com.js.database.naveen_database.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.js.database.naveen_database.Entity.Operation;
@Repository
public interface OperationRepository extends JpaRepository<Operation,Long> {
	List<Operation> findByDoctorId(Long doctorId);
}
