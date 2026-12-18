package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
//to add composite unique constraint on multiple columns
@Table(name="job_applications",
uniqueConstraints = @UniqueConstraint(columnNames = {"job_id","candidate_id"}))

//To override multiple attributes inherited from Base class
@AttributeOverrides ({
	@AttributeOverride(name="id",column = @Column(name="application_id")),
	@AttributeOverride(name="createdOn",column = @Column(name="application_date"))
}
)

@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor //non null & final
@ToString(exclude= {"appliedJob","applicant"})
public class JobApplication extends BaseEntity {

	@NonNull
	@Column(length = 1000, name = "cover_letter")
	private String coverLetter;

	
	@Enumerated(EnumType.STRING)	
	@Column(nullable = false)
	private ApplicationStatus status = ApplicationStatus.APPLIED;
	
	/*
	 * JobApplication *---->1 Job
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="job_id",nullable = false)
	private Job appliedJob;
	
	/*
	 * JobApplication *---->1 Candidate
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="candidate_id",nullable=false)
	private Candidate applicant;
	
	
}
