package com.jobportal.value.types;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

@Embeddable
/*
 * Without equals & hashCode, Hibernate cannot tell which item changed when updating the list and will delete and re-insert all rows on every update.
 */
@EqualsAndHashCode(of="certificationName",callSuper = false)
public class Certification {

	@Column(name = "certification_name", length = 150, nullable = false)
	private String certificationName;

	@Column(name = "issuing_organization", length = 100, nullable = false)
	private String issuingOrganization;

	@Column(name = "issue_date", nullable = false)
	private LocalDate issueDate;

}
