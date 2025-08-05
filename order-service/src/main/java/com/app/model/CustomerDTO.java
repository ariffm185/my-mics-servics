package com.app.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CustomerDTO {

	private Long id;
	private String fullName;
	private int age;
	private String gender;
	private String city;
	private String mobile;
	private String email;
}
