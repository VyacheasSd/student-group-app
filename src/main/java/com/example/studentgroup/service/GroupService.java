package com.example.studentgroup.service;

import com.example.studentgroup.model.Group;
import com.example.studentgroup.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class GroupService {
    
    @Autowired
    private GroupRepository groupRepository;
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<Group> findAll() {
        return groupRepository.findAll();
    }
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public Group findById(Long id) {
        return groupRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Группа не найдена с id: " + id));
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public Group save(Group group) {
        if (groupRepository.existsByName(group.getName())) {
            throw new RuntimeException("Группа с таким наименованием уже существует");
        }
        return groupRepository.save(group);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public Group update(Long id, Group groupDetails) {
        Group group = findById(id);
        group.setSpeciality(groupDetails.getSpeciality());
        group.setQualification(groupDetails.getQualification());
        group.setFormEducation(groupDetails.getFormEducation());
        group.setFaculty(groupDetails.getFaculty());
        group.setName(groupDetails.getName());
        group.setCourse(groupDetails.getCourse());
        group.setCountStudent(groupDetails.getCountStudent());
        group.setCountSubgroup(groupDetails.getCountSubgroup());
        return groupRepository.save(group);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(Long id) {
        Group group = findById(id);
        groupRepository.delete(group);
    }
    
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<Group> findByCourse(Integer course) {
        return groupRepository.findByCourse(course);
    }
}