package com.cdac.dtos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.ToString;
//@AllArgsConstructor
@ToString
public class UserDetails {
	private Long id;
	private String fullName;
	private LocalDate dob;
	public UserDetails(Long id, String fullName, LocalDate dob) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.dob = dob;
	}
	
}
