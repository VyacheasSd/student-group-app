package com.example.studentgroup.repository;

import com.example.studentgroup.model.Speciality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpecialityRepository extends JpaRepository<Speciality, Long> {
    boolean existsByNameSpecialityAndProfile(String nameSpeciality, String profile);
}