package com.example.studentgroup.repository;

import com.example.studentgroup.model.FormEducation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormEducationRepository extends JpaRepository<FormEducation, Long> {
    boolean existsByNameForm(String nameForm);
}