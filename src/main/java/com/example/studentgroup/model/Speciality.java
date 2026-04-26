package com.example.studentgroup.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "specialities")
public class Speciality {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название направления не может быть пустым")
    @Size(max = 200, message = "Название направления не может превышать 200 символов")
    @Column(name = "name_speciality", nullable = false, columnDefinition = "VARCHAR(200)")
    private String nameSpeciality;
    
    @NotBlank(message = "Профиль подготовки не может быть пустым")
    @Size(max = 200, message = "Профиль подготовки не может превышать 200 символов")
    @Column(name = "profile", nullable = false, columnDefinition = "VARCHAR(200)")
    private String profile;
    
    public Speciality() {}
    
    public Speciality(String nameSpeciality, String profile) {
        this.nameSpeciality = nameSpeciality;
        this.profile = profile;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNameSpeciality() { return nameSpeciality; }
    public void setNameSpeciality(String nameSpeciality) { this.nameSpeciality = nameSpeciality; }
    
    public String getProfile() { return profile; }
    public void setProfile(String profile) { this.profile = profile; }
}