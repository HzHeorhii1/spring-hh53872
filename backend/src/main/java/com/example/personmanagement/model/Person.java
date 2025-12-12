package com.example.personmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "persons")
public class Person {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String firstName;
    
    private String familyName;
    
    @Min(value = 0, message = "Wiek nie może być ujemny")
    private Integer age;
    
    @Embedded
    private Address address;
    
    public Person() {
        this.address = new Address();
    }
    
    public Person(String firstName, String familyName, Integer age, Address address) {
        this.firstName = firstName;
        this.familyName = familyName;
        this.age = age;
        this.address = address != null ? address : new Address();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getFamilyName() {
        return familyName;
    }
    
    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }
    
    public Integer getAge() {
        return age;
    }
    
    public void setAge(Integer age) {
        this.age = age;
    }
    
    public Address getAddress() {
        return address;
    }
    
    public void setAddress(Address address) {
        this.address = address != null ? address : new Address();
    }
}

