package com.jobportal.entities;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "skills")
@AttributeOverride(name="id",column = @Column(name="skill_id"))

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(of="skillName",callSuper = false)


public class Skill extends BaseEntity{  
	
    @Column(name="skill_name",nullable = false, unique = true, length = 100)
    private String skillName;
	
    private String category;
    
    //add your own contract between equals & hashCode
//    @Override
//    public boolean equals(Object o) {
//    	if(o instanceof Skill) {
//    		Skill s=(Skill) o;
//    		return this.skillName.equals(s.skillName);
//    	}
//    	return false;
//    }
//    @Override
//    public int hashCode() {
//    	return this.skillName.hashCode();
//    }

   
}
