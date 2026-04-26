package com.example.studentgroup.service;

import com.example.studentgroup.model.Speciality;
import com.example.studentgroup.repository.SpecialityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class SpecialityService {
    
    @Autowired
    private SpecialityRepository specialityRepository;
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<Speciality> findAll() {
        return specialityRepository.findAll();
    }
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public Speciality findById(Long id) {
        return specialityRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Направление подготовки не найдено с id: " + id));
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public Speciality save(Speciality speciality) {
        if (specialityRepository.existsByNameSpecialityAndProfile(
            speciality.getNameSpeciality(), speciality.getProfile())) {
            throw new RuntimeException("Направление подготовки с таким названием и профилем уже существует");
        }
        return specialityRepository.save(speciality);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public Speciality update(Long id, Speciality specialityDetails) {
        Speciality speciality = findById(id);
        speciality.setNameSpeciality(specialityDetails.getNameSpeciality());
        speciality.setProfile(specialityDetails.getProfile());
        return specialityRepository.save(speciality);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(Long id) {
        Speciality speciality = findById(id);
        specialityRepository.delete(speciality);
    }
}