package org.siva.rest.models;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name="students")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long rollNo;
	
	@Column(name="Full_Name", length=50, nullable=false)
	private String fullName;
	
	@Column(name="Mobile_Number", length=12, nullable=false, unique=true)
	private String mobileNumber;
	
	@Column(name="Father_Name", length=50, nullable=false)
	private String fatherName;
	
	@Column(name="Date_Of_Birth", nullable=false)
	private Date dateOfBirth;
	
	@Column(name="Address", nullable=false, length=50)
	private String address;

	@Override
	public String toString() {
		return "Roll No : " + rollNo + "\n"
			  + "Full Name : " + fullName + "\n"
			  + "Mobile Number : " + mobileNumber+ "\n"
			  + "Father Name : " + fatherName + "\n"
			  + "Date Of Birth : " + dateOfBirth + "\n"
			  + "Address : " + address;
	}
	
}
