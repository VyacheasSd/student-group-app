package com.example.studentgroup.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "form_educations")
public class FormEducation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название формы обучения не может быть пустым")
    @Size(max = 50, message = "Название формы обучения не может превышать 50 символов")
    @Column(name = "name_form", nullable = false, columnDefinition = "VARCHAR(50)")
    private String nameForm;
    
    public FormEducation() {}
    
    public FormEducation(String nameForm) {
        this.nameForm = nameForm;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNameForm() { return nameForm; }
    public void setNameForm(String nameForm) { this.nameForm = nameForm; }
}