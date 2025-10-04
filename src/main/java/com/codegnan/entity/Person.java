package com.codegnan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy=InheritanceType.TABLE_PER_CLASS)//each subclass has it parent class
public class Person {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer id;
	@NotBlank(message="Name is Mandatory")//Validation : cannot be null or empty.
	private String name;
	@Email(message="Email Should be valid")//Validation must be proper email format.
	private String email;
	@Pattern(regexp="\\d{10}",message="mobile must be 10 digits")//only 10 digits.
	private String mobile;
	@NotBlank(message="Gender is mandotory")//cannot be null or empty.
	private String gender;
	
	//constructors.
	public Person(String name, String email, String mobile, String gender) {
		super();
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.gender = gender;
	}

}
