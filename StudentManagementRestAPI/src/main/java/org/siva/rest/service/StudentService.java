package org.siva.rest.service;

import java.util.List;

import org.siva.rest.models.Student;

public interface StudentService {
	
	Student saveStudent(Student student);
	
	List<Student> getAllStudnets();
	
	Student getStudentByRollNo(Long rollNo);
	
	Student getStudentByMobileNumber(String mobileNumber);
	
	Student getStudentByFullName(String fullName);
	
	Student getStudentByFatherName(String fatherName);
	
	Student updateStudent(Student student);
	
	Boolean deleteStudent(Student student);

	Boolean deleteStudentByMobileNumber(String mobileNumber);
	

}
