package com.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CustomerDTO {

	private Long id;
	
	private String fullName;

	private int age;

	private String gender;

	private String city;

	private String mobile;

	private String email;
}
