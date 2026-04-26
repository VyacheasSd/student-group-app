package com.example.studentgroup.repository;

import com.example.studentgroup.model.Qualification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QualificationRepository extends JpaRepository<Qualification, Long> {
    boolean existsByNameQualification(String nameQualification);
}