package org.siva.rest.controller;

import java.util.List;

import org.siva.rest.models.Student;
import org.siva.rest.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/saveStudent")
	public String saveStudentInformation(@RequestBody Student student) {
		Student save = studentService.saveStudent(student);
		System.out.println(save);
		return "Studnent information saved successfully";
	}
	
	@GetMapping("/students")
	public List<Student> getAllStudents() {
		List<Student> students = studentService.getAllStudnets();
		return students;
	}
	
	@GetMapping("/student/{id}")
	public ResponseEntity<?> getStudentInformation(@PathVariable("id") Long rollNo) {	
		Student student = studentService.getStudentByRollNo(rollNo);
		if (student==null) {
			throw new StudentNotFoundException("Student information not found");
		}
		return new ResponseEntity<>(student, HttpStatus.OK);
	}
	
	@PostMapping("/student")
	public ResponseEntity<?> getStudentByMobileNumber(@RequestParam("mobile") String mobileNumber) {
		Student student = studentService.getStudentByMobileNumber(mobileNumber);
		if (student==null) {
			throw new StudentNotFoundException("This mobile number is not existed...!!!");
		}
		return new ResponseEntity<>(student, HttpStatus.OK);
	}
	
	@PostMapping("/studentInfo")
	public ResponseEntity<?> getStudentByFullName(@RequestParam("name") String fullName) {
		Student student = studentService.getStudentByFullName(fullName);
		if (student==null) {
			throw new StudentNotFoundException("This student name is not exist...!!");
		}
		return new ResponseEntity<>(student, HttpStatus.OK);
	}
	
	@GetMapping("/studentInfoByFather")
	public ResponseEntity<?> getStudentInfoByFatherName(@RequestParam("father") String fathername) {
		Student student = studentService.getStudentByFatherName(fathername);
		if (student==null) {
			throw new StudentNotFoundException("This student father name is does not exist...!!!");
		}
		return new ResponseEntity<>(student, HttpStatus.OK);
	}
	
	@PutMapping("/updateStudentInformation")
	public String updateStudentInformation(@RequestBody Student student) {
		Student updateStudent = studentService.saveStudent(student);
		System.out.println(updateStudent);
		return "Student information updated successfully";
	}	
	
	@PatchMapping("/updateStudentInformation/{id}")
	public String  updateStudentInformation(@RequestBody Student student, @PathVariable("id") Long rollNo) {
		Student updateStudent = studentService.getStudentByRollNo(rollNo);
		if (student.getFullName()!=null && student.getFullName().length()>0) 
			updateStudent.setFullName(student.getFullName());
		if (student.getFatherName()!=null && student.getFatherName().length()>0)
			updateStudent.setFatherName(student.getFatherName());
		if (student.getMobileNumber()!=null && student.getMobileNumber().length()==10)
			updateStudent.setMobileNumber(student.getMobileNumber());
		if (student.getDateOfBirth()!=null)
			updateStudent.setDateOfBirth(student.getDateOfBirth());
		if (student.getAddress()!=null && student.getAddress().length()>0)
			updateStudent.setAddress(student.getAddress());
		Student updatedStudent = studentService.updateStudent(updateStudent);
		System.out.println(updatedStudent);
		return "Student inforamtion updated successfully";
	}
	
	@DeleteMapping("/deleteStudentInformation/{id}")
	public ResponseEntity<?> deleteStudentInformation(@PathVariable("id") Long rollNo) {
		Student student = studentService.getStudentByRollNo(rollNo);
		if (student==null) {
			throw new StudentNotFoundException("Student rollno is does not exist..!!!");
		}
		Boolean isDelete = studentService.deleteStudent(student);
		if (isDelete) {
			return new ResponseEntity<>("Student information successfully deleted", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("/deleteStudent")
	public ResponseEntity<?> deleteStudentInformation(@RequestParam("mobile") String mobileNumber) {
		Student student = studentService.getStudentByMobileNumber(mobileNumber);
		if (student==null) {
			throw new StudentNotFoundException("This mobile number is does not exist...!!!");
		}
		Boolean isDelete = studentService.deleteStudentByMobileNumber(mobileNumber);
		if (isDelete) {
			return new ResponseEntity<>("Student information successfully deleted", HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
