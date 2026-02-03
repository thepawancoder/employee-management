package com.example.employee_management.controller;


import com.example.employee_management.dto.EmployeeRequestDTO;
import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.service.EmailService;
import com.example.employee_management.service.EmployeeService;

import jakarta.validation.Valid;
import tools.jackson.databind.ObjectMapper;


import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins="http://127.0.0.1:5500")
@Validated
public class EmployeeController {

   
    private final EmployeeService employeeService;
    
    private final EmailService emailService;
    
    private final ObjectMapper mapper;
    
    public EmployeeController(EmployeeService employeeService, ObjectMapper mapper, EmailService emailService) {
    	this.employeeService=employeeService;
    	this.mapper=mapper;
    	this.emailService=emailService;
    }

    @PostMapping(value = "/full", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @RequestPart("employee") @Valid String employeeData,
            @RequestPart(name="employeeImage", required=false) MultipartFile employeeImage,
            @RequestPart(name="bankImages" , required=false) List<MultipartFile> bankImages) throws Exception {
    	
    	EmployeeRequestDTO employeeDTO=mapper.readValue(employeeData,EmployeeRequestDTO.class);
    	
    	

        EmployeeResponseDTO savedEmployee =
                employeeService.createEmployee(employeeDTO, employeeImage, bankImages);
        
        //send mail
        emailService.sendEmail(
        		savedEmployee.getEmail(),
        		"Wellcome" + savedEmployee.getName(),
        		"Hello  " + savedEmployee
        		);

        return ResponseEntity.ok(savedEmployee); 
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployee() {
    	
    	return ResponseEntity.ok(employeeService.getAllEmployee());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        
    	EmployeeResponseDTO employee=employeeService.getEmployeeById(id);
        
        return ResponseEntity.ok(employee);
    }

    @PutMapping(value="/{id}" , consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
    		@PathVariable Long id, 
    		@RequestPart("employee") String empDTO,
    		@RequestPart(value="employeeImage", required = false) MultipartFile employeeImage,
    		@RequestPart(value="bankImages" , required=false) List<MultipartFile> bankImages) throws IOException{
    	
    	    EmployeeRequestDTO requestDTO=mapper.readValue(empDTO, EmployeeRequestDTO.class);
    	    
        
        return ResponseEntity.ok(employeeService.updateEmployee(id, requestDTO, employeeImage, bankImages)); 
                                  
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
