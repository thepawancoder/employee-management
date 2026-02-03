package com.example.employee_management.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.AuthorityUtils;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.employee_management.employeeRepository.EmployeeRepository;
import com.example.employee_management.modal.Employee;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private EmployeeRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        
        Employee user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        
      
        String roleName = user.getRole();
        if(!roleName.startsWith("ROLE_")) {
        	roleName = "ROLE_" + roleName;
        }
        


        // 3. Return the Spring Security User object
        return new org.springframework.security.core.userdetails.User(
        	    user.getEmail(),
        	    user.getPassward(),
        	    AuthorityUtils.createAuthorityList(roleName)
        	   
        );
    }
}