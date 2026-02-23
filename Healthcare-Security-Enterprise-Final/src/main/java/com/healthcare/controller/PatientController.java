package com.healthcare.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
@RestController
@RequestMapping("/api/patients")
public class PatientController{
@GetMapping("/{id}")
@PreAuthorize("hasRole('DOCTOR') or hasRole('ADMIN')")
public String getPatient(@PathVariable Long id){
return "Secure Patient Record "+id;
}}