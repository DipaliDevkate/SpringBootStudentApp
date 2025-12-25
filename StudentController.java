package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class StudentController {
	@Autowired
StudentService studService;
	
	@GetMapping("/")
	public List<Student> getAllStudents(){
		return studService.getAllStudents();
	}
//===================================================================
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
		return studService.getStudentById(id);
	}
//==================================================================
	@PostMapping("/")
	public String addStudent(@RequestBody Student s) {
		return studService.addStudent(s);
	}
//=====================================================================
	
	@PutMapping("/")
	public String updateStudent(@RequestBody Student s) {
		return studService.updateStudent(s);
	}
//=====================================================================
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		return studService.deleteStudent(id);
	}
}
