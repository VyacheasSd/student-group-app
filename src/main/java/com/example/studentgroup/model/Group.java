package com.example.studentgroup.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "groups_table")
public class Group {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_speciality", nullable = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    private Speciality speciality;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_qualification", nullable = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    private Qualification qualification;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_form_education", nullable = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    private FormEducation formEducation;
    
    @NotBlank(message = "Название факультета не может быть пустым")
    @Size(max = 200, message = "Название факультета не может превышать 200 символов")
    @Column(name = "faculty", nullable = false, columnDefinition = "VARCHAR(200)")
    private String faculty;
    
    @NotBlank(message = "Наименование группы не может быть пустым")
    @Size(max = 50, message = "Наименование группы не может превышать 50 символов")
    @Column(name = "name", nullable = false, unique = true, columnDefinition = "VARCHAR(50)")
    private String name;
    
    @Min(value = 1, message = "Курс должен быть от 1 до 6")
    @Max(value = 6, message = "Курс должен быть от 1 до 6")
    @Column(name = "course", nullable = false)
    private Integer course;
    
    @Min(value = 1, message = "Количество студентов должно быть не менее 1")
    @Max(value = 50, message = "Количество студентов должно быть не более 50")
    @Column(name = "count_student", nullable = false)
    private Integer countStudent;
    
    @Min(value = 1, message = "Количество подгрупп должно быть не менее 1")
    @Max(value = 10, message = "Количество подгрупп должно быть не более 10")
    @Column(name = "count_subgroup", nullable = false)
    private Integer countSubgroup;
    
    public Group() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Speciality getSpeciality() { return speciality; }
    public void setSpeciality(Speciality speciality) { this.speciality = speciality; }
    
    public Qualification getQualification() { return qualification; }
    public void setQualification(Qualification qualification) { this.qualification = qualification; }
    
    public FormEducation getFormEducation() { return formEducation; }
    public void setFormEducation(FormEducation formEducation) { this.formEducation = formEducation; }
    
    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getCourse() { return course; }
    public void setCourse(Integer course) { this.course = course; }
    
    public Integer getCountStudent() { return countStudent; }
    public void setCountStudent(Integer countStudent) { this.countStudent = countStudent; }
    
    public Integer getCountSubgroup() { return countSubgroup; }
    public void setCountSubgroup(Integer countSubgroup) { this.countSubgroup = countSubgroup; }
}