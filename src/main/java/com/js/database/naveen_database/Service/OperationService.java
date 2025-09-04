package com.js.database.naveen_database.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.js.database.naveen_database.Dto.OperationDto;
import com.js.database.naveen_database.Entity.Doctor;
import com.js.database.naveen_database.Entity.Operation;
import com.js.database.naveen_database.Repository.DoctorRepo;
import com.js.database.naveen_database.Repository.OperationRepository;
@Service
public class OperationService {

    @Autowired
    private OperationRepository operationRepo;

    @Autowired
    private DoctorRepo doctorRepo;

    public Operation convertToEntity(OperationDto dto) {
        Operation operation = new Operation();
        operation.setOperationid(dto.getOperationid());
        operation.setOperationname(dto.getOperationname());
        operation.setPatientname(dto.getPatientname());
        operation.setNotes(dto.getNotes());
        Doctor doctor = doctorRepo.findById(dto.getDoctorId())
            .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + dto.getDoctorId()));
        operation.setDoctor(doctor);

        return operation;
    }

    public OperationDto convertToDto(Operation operation) {
        Long doctorId = null;
        if (operation.getDoctor() != null) {
            doctorId = operation.getDoctor().getId();
        }

        return new OperationDto(
            operation.getOperationid(),
            operation.getOperationname(),
            operation.getPatientname(),
            operation.getNotes(),
            doctorId
        );
    }


    public OperationDto createOperation(OperationDto dto) {
        Operation operation = convertToEntity(dto);
        Operation saved = operationRepo.save(operation);
        return convertToDto(saved);
    }
    

    public Optional<OperationDto> getOperationById(Long id) {
           return operationRepo.findById(id)
                   .map(this::convertToDto);
       }
    public List<OperationDto> getOperationsByDoctorId(Long doctorId) {
        return operationRepo.findByDoctorId(doctorId)
            .stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    public List<OperationDto> getAllOperations() {
           return operationRepo.findAll()
                   .stream()
                   .map(this::convertToDto)
                   .collect(Collectors.toList());
       }
    
    public String deleteOperationById(Long id) {
        if (operationRepo.existsById(id)) {
            operationRepo.deleteById(id);
            return "Operation with ID " + id + " deleted successfully.";
        } else {
            return "Operation with ID " + id + " not found.";
        }
    }

}
