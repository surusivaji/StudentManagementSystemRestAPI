package org.siva.rest.repository;

import org.siva.rest.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.transaction.Transactional;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
	@Query("select student from Student student where student.mobileNumber=:mobileNumber")
	Student findByMobileNumber(String mobileNumber);
	
	@Query("select student from Student student where student.fullName=:fullName")
	Student findByFullName(String fullName);
	
	@Query("select student from Student student where student.fatherName=:fatherName")
	Student findByFatherName(String fatherName);
	
	@Transactional
	@Modifying
	@Query("delete from Student student where student.mobileNumber=:mobileNumber")
	Integer deleteByMobileNumber(String mobileNumber);

}
