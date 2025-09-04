package com.js.database.naveen_database.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.js.database.naveen_database.Dto.OperationDto;
import com.js.database.naveen_database.Entity.Operation;
import com.js.database.naveen_database.Repository.OperationRepository;
import com.js.database.naveen_database.Service.OperationService;

@RestController
@CrossOrigin(origins="*")
@RequestMapping("/operation") 
public class OperationController {

    @Autowired
    private OperationService operationService;


    @GetMapping("/all")
       public ResponseEntity<List<OperationDto>> getAllOperations() {
           List<OperationDto> dtos = operationService.getAllOperations();
           return ResponseEntity.ok(dtos);
       }
    @GetMapping("/{id}")
       public ResponseEntity<OperationDto> getOperationById(@PathVariable Long id) {
           return operationService.getOperationById(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
       }
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<OperationDto>> getOperationsByDoctorId(@PathVariable Long doctorId) {
        List<OperationDto> operations = operationService.getOperationsByDoctorId(doctorId);
        return ResponseEntity.ok(operations);
    }

    @PostMapping("/add")
    public ResponseEntity<OperationDto> createOperation(@RequestBody OperationDto operationDto) {
        OperationDto created = operationService.createOperation(operationDto);
        return ResponseEntity.ok(created);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOperation(@PathVariable Long id) {
        String result = operationService.deleteOperationById(id);
        if (result.contains("deleted successfully")) {
            return ResponseEntity.ok(result); // 200 OK with success message
        } else {
            return ResponseEntity.status(404).body(result); // 404 Not Found with message
        }
    }
}