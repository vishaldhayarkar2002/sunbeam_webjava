package com.jobportal.entities;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "companies")
@AttributeOverride(name="id",column = @Column(name="company_id"))
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
@ToString(exclude={"jobs","myDetails"})
public class Company extends BaseEntity{

    @NonNull
    @Column(nullable = false, unique = true, length = 100,name="company_name")
    private String companyName;

    @NonNull
    @Column(nullable = false, length = 50)
    private String location;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private Industry industry;
    
    private boolean status=true;//for soft delete
    /*
     * Company 1----->1 LoginDetails
     */
    @OneToOne(fetch = FetchType.LAZY) //mandatory -otherwise MappingException
    @JoinColumn(name="user_id",nullable = false)
    private LoginDetails myDetails;
    /*
     * Esatblish one -> many Company 1->* Jobs
     */
    @OneToMany(mappedBy = "myCompany")
    private List<Job> jobs=new ArrayList<>();
    
   
    
   
    
}