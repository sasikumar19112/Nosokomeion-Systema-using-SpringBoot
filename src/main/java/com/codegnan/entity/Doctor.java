package com.codegnan.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
/* Doctor extends person and adds doctor specific fields.
 * A doctor can have multiple visits. (one-to-many relationship)
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(callSuper=true)//include person fields in equals / hashcode
public class Doctor extends Person {
	@NotBlank(message="specialization is mandatory")
	 private String specialization;
	@Min(value=0,message="Experience cannot be negative")
	 private Integer experience;
	@NotBlank(message="Degree are mandotory")
	 private String degrees;
	@Min(value=0, message="salary cannot be negative")
	 private Double salary;
	@OneToMany(mappedBy="doctor", cascade=CascadeType.ALL)
	@JsonIgnore //prevent infinite recursion when converting to json
	 private List<Visit> visits;
	

}
