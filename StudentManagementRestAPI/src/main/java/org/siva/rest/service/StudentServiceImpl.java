package org.siva.rest.service;

import java.util.List;
import java.util.Optional;

import org.siva.rest.models.Student;
import org.siva.rest.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student saveStudent(Student student) {
		try {
			Student save = studentRepository.save(student);
			return save;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	@Override
	public List<Student> getAllStudnets() {
		try {
			List<Student> students = studentRepository.findAll();
			return students;
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public Student getStudentByRollNo(Long rollNo) {
		try {
			Optional<Student> optional = studentRepository.findById(rollNo);
			return optional.get();
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public Student getStudentByMobileNumber(String mobileNumber) {
		try {
			Student student = studentRepository.findByMobileNumber(mobileNumber);
			return student;
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public Student getStudentByFullName(String fullName) {
		try {
			Student student = studentRepository.findByFullName(fullName);
			return student;
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public Student getStudentByFatherName(String fatherName) {
		try {
			Student student = studentRepository.findByFatherName(fatherName);
			return student;
		} catch (Exception e) {
			return null;
		}
	}
	
	@Override
	public Student updateStudent(Student student) {
		try {
			Student update = studentRepository.save(student);
			return update;
		} catch (Exception e) {
			return null;
		}
	}
	
	
	@Override
	public Boolean deleteStudent(Student student) {
		try {
			studentRepository.delete(student);
			return true;
		} catch (Exception e) {
			return false;
		}
	}
	
	@Override
	public Boolean deleteStudentByMobileNumber(String mobileNumber) {
		try {
			Integer rows = studentRepository.deleteByMobileNumber(mobileNumber);
			if (rows!=0) {
				return true;
			}
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

}
