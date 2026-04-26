package com.example.studentgroup.service;

import com.example.studentgroup.model.FormEducation;
import com.example.studentgroup.repository.FormEducationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class FormEducationService {
    
    @Autowired
    private FormEducationRepository formEducationRepository;
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<FormEducation> findAll() {
        return formEducationRepository.findAll();
    }
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public FormEducation findById(Long id) {
        return formEducationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Форма обучения не найдена с id: " + id));
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public FormEducation save(FormEducation formEducation) {
        if (formEducationRepository.existsByNameForm(formEducation.getNameForm())) {
            throw new RuntimeException("Форма обучения с таким названием уже существует");
        }
        return formEducationRepository.save(formEducation);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public FormEducation update(Long id, FormEducation formEducationDetails) {
        FormEducation formEducation = findById(id);
        formEducation.setNameForm(formEducationDetails.getNameForm());
        return formEducationRepository.save(formEducation);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(Long id) {
        FormEducation formEducation = findById(id);
        formEducationRepository.delete(formEducation);
    }
}