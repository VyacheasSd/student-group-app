package com.example.studentgroup.service;

import com.example.studentgroup.model.Group;
import com.example.studentgroup.model.Speciality;
import com.example.studentgroup.model.Qualification;
import com.example.studentgroup.model.FormEducation;
import com.example.studentgroup.repository.GroupRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GroupServiceTest {
    
    @Mock
    private GroupRepository groupRepository;
    
    @InjectMocks
    private GroupService groupService;
    
    private Group group;
    private Speciality speciality;
    private Qualification qualification;
    private FormEducation formEducation;
    
    @BeforeEach
    void setUp() {
        speciality = new Speciality();
        speciality.setId(1L);
        speciality.setNameSpeciality("ИВТ");
        speciality.setProfile("ПО");
        
        qualification = new Qualification();
        qualification.setId(1L);
        qualification.setNameQualification("Бакалавр");
        
        formEducation = new FormEducation();
        formEducation.setId(1L);
        formEducation.setNameForm("Очная");
        
        group = new Group();
        group.setId(1L);
        group.setName("ИВТ-41");
        group.setFaculty("ИИТ");
        group.setCourse(4);
        group.setCountStudent(25);
        group.setCountSubgroup(2);
        group.setSpeciality(speciality);
        group.setQualification(qualification);
        group.setFormEducation(formEducation);
    }
    
    @Test
    void testFindAll() {
        when(groupRepository.findAll()).thenReturn(Arrays.asList(group));
        
        List<Group> groups = groupService.findAll();
        
        assertNotNull(groups);
        assertEquals(1, groups.size());
        assertEquals("ИВТ-41", groups.get(0).getName());
        verify(groupRepository, times(1)).findAll();
    }
    
    @Test
    void testFindById() {
        when(groupRepository.findById(1L)).thenReturn(Optional.of(group));
        
        Group found = groupService.findById(1L);
        
        assertNotNull(found);
        assertEquals(1L, found.getId());
        assertEquals("ИВТ-41", found.getName());
        verify(groupRepository, times(1)).findById(1L);
    }
    
    @Test
    void testFindByIdNotFound() {
        when(groupRepository.findById(999L)).thenReturn(Optional.empty());
        
        Exception exception = assertThrows(RuntimeException.class, () -> {
            groupService.findById(999L);
        });
        
        assertEquals("Группа не найдена с id: 999", exception.getMessage());
        verify(groupRepository, times(1)).findById(999L);
    }
    
    @Test
    void testSaveGroup() {
        when(groupRepository.existsByName(anyString())).thenReturn(false);
        when(groupRepository.save(any(Group.class))).thenReturn(group);
        
        Group saved = groupService.save(group);
        
        assertNotNull(saved);
        assertEquals("ИВТ-41", saved.getName());
        verify(groupRepository, times(1)).existsByName("ИВТ-41");
        verify(groupRepository, times(1)).save(group);
    }
    
    @Test
    void testSaveGroupDuplicateName() {
        when(groupRepository.existsByName("ИВТ-41")).thenReturn(true);
        
        Exception exception = assertThrows(RuntimeException.class, () -> {
            groupService.save(group);
        });
        
        assertEquals("Группа с таким наименованием уже существует", exception.getMessage());
        verify(groupRepository, times(1)).existsByName("ИВТ-41");
        verify(groupRepository, never()).save(any(Group.class));
    }
    
    @Test
    void testUpdateGroup() {
        Group updatedGroup = new Group();
        updatedGroup.setName("ИВТ-42");
        updatedGroup.setFaculty("ИИТ");
        updatedGroup.setCourse(4);
        updatedGroup.setCountStudent(30);
        updatedGroup.setCountSubgroup(2);
        updatedGroup.setSpeciality(speciality);
        updatedGroup.setQualification(qualification);
        updatedGroup.setFormEducation(formEducation);
        
        when(groupRepository.findById(1L)).thenReturn(Optional.of(group));
        when(groupRepository.save(any(Group.class))).thenReturn(updatedGroup);
        
        Group result = groupService.update(1L, updatedGroup);
        
        assertNotNull(result);
        assertEquals("ИВТ-42", result.getName());
        assertEquals(30, result.getCountStudent());
        verify(groupRepository, times(1)).findById(1L);
        verify(groupRepository, times(1)).save(group);
    }
    
    @Test
    void testDeleteGroup() {
        when(groupRepository.findById(1L)).thenReturn(Optional.of(group));
        doNothing().when(groupRepository).delete(group);
        
        groupService.delete(1L);
        
        verify(groupRepository, times(1)).findById(1L);
        verify(groupRepository, times(1)).delete(group);
    }
    
    @Test
    void testFindByCourse() {
        when(groupRepository.findByCourse(4)).thenReturn(Arrays.asList(group));
        
        List<Group> groups = groupService.findByCourse(4);
        
        assertNotNull(groups);
        assertEquals(1, groups.size());
        assertEquals(4, groups.get(0).getCourse());
        verify(groupRepository, times(1)).findByCourse(4);
    }
}