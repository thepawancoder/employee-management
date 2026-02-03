package com.example.employee_management.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
   
import java.util.List;


import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.employee_management.dto.BankDTO; 

import com.example.employee_management.dto.EmployeeRequestDTO;
import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.modal.Employee;
import com.example.employee_management.modal.EmployeeBankDetails;

import jakarta.transaction.Transactional;

import com.example.employee_management.employeeRepository.EmployeeRepository;
import com.example.employee_management.exception.EmployeeNotFoundException;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
     private FileStorageService fileStorageService;

    
    private Employee mapToEmployeeEntity(EmployeeRequestDTO requestDTO) {
    	
        Employee employee = new Employee();
        
        employee.setName(requestDTO.getName());   
        
        employee.setUsername(requestDTO.getUsername());
        
        employee.setRole(requestDTO.getRole());
        
        employee.setEmail(requestDTO.getEmail());
        
        employee.setPassward(requestDTO.getPassword());
        
        employee.setDob(requestDTO.getDob());
        
        employee.setSallary(requestDTO.getSalary());
        
        employee.setGender(requestDTO.getGender());
        
        employee.setStatus(requestDTO.getStatus());
        
        employee.setAddress(requestDTO.getAddress());
        
        employee.setDesignation(requestDTO.getDesignation());

        
        List<EmployeeBankDetails> bankDetails = requestDTO.getBank().stream()
            .map(bankDTO -> {
            	
                EmployeeBankDetails bankDetail = new EmployeeBankDetails();
                bankDetail.setBankName(bankDTO.getBankName());
                bankDetail.setAccountNo(bankDTO.getAccountNo());
                bankDetail.setIfscCode(bankDTO.getIfscCode());    
                bankDetail.setEmployee(employee);  
                return bankDetail;
            })
            .collect(Collectors.toList());

        employee.setBankDetails(bankDetails);
        return employee;
    }

    
    private EmployeeResponseDTO mapEntityToResponse(Employee employee) {
        
        List<BankDTO> bankDTOList = employee.getBankDetails().stream()
            .map(bankDetail -> new BankDTO(
            		
                bankDetail.getBankName(),
                bankDetail.getAccountNo(),
                bankDetail.getIfscCode(),
                bankDetail.getEmpImg()
            ))
            .collect(Collectors.toList());

        return new EmployeeResponseDTO(
        		
            employee.getId(),
            
            employee.getEmpcode(),
            
            employee.getName(),
            
            employee.getUsername(),
            
            employee.getEmail(),
            
            employee.getDob(),
            
            employee.getSallary(),
            
            employee.getGender(),
            
            employee.getStatus(),
            
            employee.getAddress(),
            
            employee.getDesignation(),
            
            employee.getImagePath(),
            
            bankDTOList
        );
    }

    @Transactional
    public EmployeeResponseDTO createEmployee(
            EmployeeRequestDTO requestDTO,
            MultipartFile employeeImage,
            List<MultipartFile> bankImages) {
        
    	if(employeeRepository.existsByEmail(requestDTO.getEmail())) {
    		throw new RuntimeException("Email already Existing. Please Use different email.");
    	}
    	
        Employee employee = mapToEmployeeEntity(requestDTO);

        String empCode = employeeRepository.generateEmployeeCode();
        
        employee.setEmpcode(empCode);
        
        String encryptedPassword = passwordEncoder.encode(requestDTO.getPassword());
        employee.setPassward(encryptedPassword);

        if (!employee.getRole().startsWith("ROLE_")) {
            employee.setRole("ROLE_" + employee.getRole());
        }
        
        if (employeeImage != null && !employeeImage.isEmpty()) {
        	
            String empImgPath =
                    fileStorageService.saveEmployeeImage(employeeImage, empCode);
            
            employee.setImagePath(empImgPath);
        }

                                                
        Employee savedEmployee = employeeRepository.save(employee);

        
        List<EmployeeBankDetails> bankDetails = savedEmployee.getBankDetails();

        for (int i = 0; i < bankDetails.size(); i++) {
            if (bankImages != null && bankImages.size() > i) {
            	
                MultipartFile bankImage = bankImages.get(i);

                if (bankImage != null && !bankImage.isEmpty()) {
                	
                	int bankIndex = i+1;
                	
                    String bankImgPath =
                            fileStorageService.saveBankImage(
                                    bankImage,
                                    savedEmployee.getEmpcode(),
                                    bankIndex);

                    bankDetails.get(i).setEmpImg(bankImgPath);
                }
            }
        }
        
        Employee finalEmployee;
        try {
         finalEmployee = employeeRepository.save(savedEmployee);
        
        }catch(DataIntegrityViolationException e) {
        	throw new RuntimeException("Failed to save Employee: Email must be Unique.");
        }
        
        return mapEntityToResponse(finalEmployee);
    }


    
    public List<EmployeeResponseDTO> getAllEmployee() {
    	
        List<Employee> employees = employeeRepository.findAll();
        
        return employees.stream()
        		
            .map(this::mapEntityToResponse)
            
            .collect(Collectors.toList());
    }

    
    public EmployeeResponseDTO getEmployeeById(Long id) {
    	
        Employee employee = employeeRepository.findById(id)
        		.orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " Does not Exist"));
        
        return mapEntityToResponse(employee); 
    }

    
    @Transactional
    public EmployeeResponseDTO updateEmployee(Long id,
    		
                                      EmployeeRequestDTO employeeDTO,
                                      
                                      MultipartFile employeeImage,
                                      
                                      List<MultipartFile> bankImages) throws IOException {

         
        Employee employee = employeeRepository.findById(id)
        		
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id" + id + "Does not Exist"));

        
        employee.setName(employeeDTO.getName());
        
        employee.setUsername(employeeDTO.getUsername());
        
        employee.setRole(employeeDTO.getRole());
        
        employee.setEmail(employeeDTO.getEmail());
        
        employee.setPassward(employeeDTO.getPassword());
        
        employee.setDob(employeeDTO.getDob());
        
        employee.setSallary(employeeDTO.getSalary());
        
        employee.setGender(employeeDTO.getGender());
        
        employee.setStatus(employeeDTO.getStatus());
        
        employee.setAddress(employeeDTO.getAddress());
        
        employee.setDesignation(employeeDTO.getDesignation());

       
        if (employeeImage != null && !employeeImage.isEmpty()) {
           
            if (employee.getImagePath() != null) {
            	
                Path oldImgPath = fileStorageService.getEmployeeUploadDir().resolve(employee.getImagePath());
                
                Files.deleteIfExists(oldImgPath);
            }
         
            String newImgName = fileStorageService.saveEmployeeImage(employeeImage, employee.getEmpcode());
            
            employee.setImagePath(newImgName);
        }

        
        
        for (EmployeeBankDetails oldBank : employee.getBankDetails()) {
        	
            if (oldBank.getEmpImg() != null) {
            	
                Path oldBankPath = fileStorageService.getBankUploadDir().resolve(oldBank.getEmpImg());
                
                Files.deleteIfExists(oldBankPath);
            }
        }
        employee.getBankDetails().clear();

     
        if (employeeDTO.getBank() != null) {
        	
            for (int i = 0; i < employeeDTO.getBank().size(); i++) {
            	
                BankDTO bankDTO = employeeDTO.getBank().get(i);
                
                EmployeeBankDetails bankDetail = new EmployeeBankDetails();
                
                bankDetail.setBankName(bankDTO.getBankName());
                
                bankDetail.setAccountNo(bankDTO.getAccountNo());
                
                bankDetail.setIfscCode(bankDTO.getIfscCode());
                
                bankDetail.setEmployee(employee);

              
                if (bankImages != null && bankImages.size() > i) {
                	
                    MultipartFile bankImage = bankImages.get(i);
                    
                    if (bankImage != null && !bankImage.isEmpty()) {
                    	
                        String bankImgName = fileStorageService.saveBankImage(
                        		
                                bankImage,
                                
                                employee.getEmpcode(),
                                i + 1
                        );
                        bankDetail.setEmpImg(bankImgName);
                    }
                }

                employee.getBankDetails().add(bankDetail);
            }
        }

       
        Employee updatedEmployee = employeeRepository.save(employee);

     
        return mapEntityToResponse(updatedEmployee);
    }

    


    
    public void deleteEmployee(Long id) {
    	
        employeeRepository.deleteById(id);
    }
}
