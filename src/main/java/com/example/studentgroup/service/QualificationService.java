package com.example.studentgroup.service;

import com.example.studentgroup.model.Qualification;
import com.example.studentgroup.repository.QualificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class QualificationService {
    
    @Autowired
    private QualificationRepository qualificationRepository;
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<Qualification> findAll() {
        return qualificationRepository.findAll();
    }
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public Qualification findById(Long id) {
        return qualificationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Квалификация не найдена с id: " + id));
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public Qualification save(Qualification qualification) {
        if (qualificationRepository.existsByNameQualification(qualification.getNameQualification())) {
            throw new RuntimeException("Квалификация с таким названием уже существует");
        }
        return qualificationRepository.save(qualification);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public Qualification update(Long id, Qualification qualificationDetails) {
        Qualification qualification = findById(id);
        qualification.setNameQualification(qualificationDetails.getNameQualification());
        return qualificationRepository.save(qualification);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(Long id) {
        Qualification qualification = findById(id);
        qualificationRepository.delete(qualification);
    }
}