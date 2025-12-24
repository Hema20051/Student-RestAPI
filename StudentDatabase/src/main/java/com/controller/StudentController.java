package com.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {
	private List<Student> studentList = new ArrayList<>();
	@GetMapping
	public List<Student> getAllStudents(){
		return studentList;
	}
	//POST
	@PostMapping
	public String addStudent(@RequestBody Student student) {
		studentList.add(student);
		return "Student added successfully";
		
	}
	//GET
	@GetMapping("/{id}")
	public Student getStudentByID(@PathVariable int id) {
		for(Student student : studentList) {
			if(student.getId()==id) {
				return student;
			}
		}
		return null;
	}
	//PUT
	@PutMapping("/{id}")
	public String updateStudent(@PathVariable int id,@RequestBody Student updatedStudent) {
		for(Student student: studentList) {
			if(student.getId()==id) {
				student.setName(updatedStudent.getName());
				student.setCourse(updatedStudent.getCourse());
				student.setDept(updatedStudent.getDept());
				student.setFees(updatedStudent.getFees());
				student.setCollege(updatedStudent.getCollege());
				student.setCity(updatedStudent.getCity());
			
				return "Student updated successfully";
			}
		}
		return "Student not found";
	}
	//DELETE
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable int id) {
		Iterator<Student> iterator =studentList.iterator();
		while(iterator.hasNext()) {
			Student student = iterator.next();
			if(student.getId() == id) {
				iterator.remove();
				return "student deleted successfully";
			}
			
		}
		return "student not found";
	}
	

}
