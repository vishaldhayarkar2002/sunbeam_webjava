package com.cdac.entities;
/*
 * Eg - (user_id, created_on, last_updated, full_name, email, 
 * password, dob, phone, role, reg_amount)

 */

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
//lombok annotations
@NoArgsConstructor
//Generates a parameterized ctor using non-null & final fields
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = "password")
//JPA annotations
@Entity //declares entity class used for persistence
//to specify table name
@Table(name="users")
public class User {
	@Id //to add PK constraint
	//for automatic ID generation
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//(strategy = GenerationType.AUTO) -> Mysql creates additional sequence table - to get ids . To use auto increment - GenerationType.IDENTITY
	//specify col name
	@Column(name="user_id")
	private Long userId;
	//generates creation date | time | timestamp
	@CreationTimestamp
	@Column(name="created_on")
	private LocalDate createdOn;
	//generates updated date | time | datetime
	@UpdateTimestamp
	@Column(name="last_updated")
	private LocalDateTime lastUpdated;
	@NonNull
	@Column(name="full_name",length = 50,nullable = false)//varchar(50), NOT NULL
	private String fullName;
	@NonNull
	@Column(length = 50,nullable = false,unique = true)//varchar(50), NOT NULL,UNIQUE
	private String email;
	@NonNull
	@Column(length = 300,nullable = false)
	private String password;
	@NonNull //to include this field in parameterized ctor
	@Column(nullable = false)//NOT NULL
	private LocalDate dob;
	@NonNull
	@Column(length = 20,unique = true,nullable = false)
	private String phone;
	//to create column - varchar | enum
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserRole role=UserRole.ROLE_CANDIDATE;
	@NonNull
	@Column(name="reg_amount",nullable = false)
	private Integer regAmount;

}
