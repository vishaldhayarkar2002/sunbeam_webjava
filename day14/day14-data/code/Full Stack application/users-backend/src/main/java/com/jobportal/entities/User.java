package com.jobportal.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="users")
/*
 * To replace inherited column by sub class specific names
 */
@AttributeOverride(name = "id",column = @Column(name="user_id"))
@NoArgsConstructor //mandatory for persistence
/*
 * Lombok Creates a parameterized constructor with fields
 * - final
 * - non null fields
 */
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = "password")
public class User extends BaseEntity {
	
	

	@NonNull
	@Column( nullable = false, length = 50)
	private String fullName;

	@NonNull
	@Column(nullable = false, unique = true, length = 100)
	private String email;
	
	@NonNull
	@Column(nullable = false)
	private String password;
	
	
	@Enumerated(EnumType.STRING)
	@JsonProperty("userRole") //JSON property name
	private Role role;
	
	@NonNull
	private Integer regAmount;
	
	@NonNull
	@Column(length = 20,unique = true)
	private String phone;
	
	private LocalDate dob;
	
	private boolean status = true;//for soft delete operation

}
