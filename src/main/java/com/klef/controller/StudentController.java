package com.klef.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.model.Faculty;
import com.klef.model.Student;
import com.klef.service.StudentService;

@RestController
@RequestMapping("studentapi")
@CrossOrigin("*")
public class StudentController {

	@Autowired
	private StudentService service;
	
	@GetMapping("/")
	public String studenthome() {
		return "Student controller home page";
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> checkstudentlogin(@RequestBody Student s) {
		try {
			Student student=service.checkStudentLogin(s.getEmail(), s.getPassword());
			if(student!=null) {
				return ResponseEntity.status(200).body(student);
			}else {
				return ResponseEntity.status(401).body("Student login failed");
			}
			
		}catch(Exception e) {
			return ResponseEntity.status(500).body(e.getMessage());
		}
	}
}