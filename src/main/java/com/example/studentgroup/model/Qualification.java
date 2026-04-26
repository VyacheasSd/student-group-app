package com.example.studentgroup.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "qualifications")
public class Qualification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название квалификации не может быть пустым")
    @Size(max = 100, message = "Название квалификации не может превышать 100 символов")
    @Column(name = "name_qualification", nullable = false, columnDefinition = "VARCHAR(100)")
    private String nameQualification;
    
    public Qualification() {}
    
    public Qualification(String nameQualification) {
        this.nameQualification = nameQualification;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNameQualification() { return nameQualification; }
    public void setNameQualification(String nameQualification) { this.nameQualification = nameQualification; }
}