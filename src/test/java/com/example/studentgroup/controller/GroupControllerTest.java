package com.example.studentgroup.controller;

import com.example.studentgroup.model.Group;
import com.example.studentgroup.model.Speciality;
import com.example.studentgroup.model.Qualification;
import com.example.studentgroup.model.FormEducation;
import com.example.studentgroup.service.GroupService;
import com.example.studentgroup.service.SpecialityService;
import com.example.studentgroup.service.QualificationService;
import com.example.studentgroup.service.FormEducationService;
import com.example.studentgroup.config.SecurityConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.Collections;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GroupController.class)
@Import(SecurityConfig.class)
public class GroupControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private GroupService groupService;
    
    @MockBean
    private SpecialityService specialityService;
    
    @MockBean
    private QualificationService qualificationService;
    
    @MockBean
    private FormEducationService formEducationService;
    
    private Group testGroup;
    private Speciality testSpeciality;
    private Qualification testQualification;
    private FormEducation testFormEducation;
    
    @BeforeEach
    void setUp() {
        testSpeciality = new Speciality();
        testSpeciality.setId(1L);
        testSpeciality.setNameSpeciality("Информатика и вычислительная техника");
        testSpeciality.setProfile("Программное обеспечение");
        
        testQualification = new Qualification();
        testQualification.setId(1L);
        testQualification.setNameQualification("Бакалавр");
        
        testFormEducation = new FormEducation();
        testFormEducation.setId(1L);
        testFormEducation.setNameForm("Очная");
        
        testGroup = new Group();
        testGroup.setId(1L);
        testGroup.setName("ИВТ-41");
        testGroup.setFaculty("Институт информационных технологий");
        testGroup.setCourse(4);
        testGroup.setCountStudent(25);
        testGroup.setCountSubgroup(2);
        testGroup.setSpeciality(testSpeciality);
        testGroup.setQualification(testQualification);
        testGroup.setFormEducation(testFormEducation);
    }
    
    @Test
    @WithMockUser(roles = "USER")
    void testListGroups() throws Exception {
        when(groupService.findAll()).thenReturn(Arrays.asList(testGroup));
        
        mockMvc.perform(get("/groups"))
            .andExpect(status().isOk())
            .andExpect(view().name("groups/list"))
            .andExpect(model().attributeExists("groups"));
        
        verify(groupService, times(1)).findAll();
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateGroupForm() throws Exception {
        when(specialityService.findAll()).thenReturn(Arrays.asList(testSpeciality));
        when(qualificationService.findAll()).thenReturn(Arrays.asList(testQualification));
        when(formEducationService.findAll()).thenReturn(Arrays.asList(testFormEducation));
        
        mockMvc.perform(get("/groups/new"))
            .andExpect(status().isOk())
            .andExpect(view().name("groups/form"))
            .andExpect(model().attributeExists("group"))
            .andExpect(model().attributeExists("specialities"))
            .andExpect(model().attributeExists("qualifications"))
            .andExpect(model().attributeExists("formeducations"));
        
        verify(specialityService, times(1)).findAll();
        verify(qualificationService, times(1)).findAll();
        verify(formEducationService, times(1)).findAll();
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testSaveGroup() throws Exception {
        when(groupService.save(any(Group.class))).thenReturn(testGroup);
        
        mockMvc.perform(post("/groups/save")
                .with(csrf())
                .param("name", "ИВТ-41")
                .param("faculty", "Институт информационных технологий")
                .param("course", "4")
                .param("countStudent", "25")
                .param("countSubgroup", "2")
                .param("speciality.id", "1")
                .param("qualification.id", "1")
                .param("formEducation.id", "1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/groups"));
        
        verify(groupService, times(1)).save(any(Group.class));
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testEditGroupForm() throws Exception {
        when(groupService.findById(1L)).thenReturn(testGroup);
        when(specialityService.findAll()).thenReturn(Arrays.asList(testSpeciality));
        when(qualificationService.findAll()).thenReturn(Arrays.asList(testQualification));
        when(formEducationService.findAll()).thenReturn(Arrays.asList(testFormEducation));
        
        mockMvc.perform(get("/groups/edit/{id}", 1L))
            .andExpect(status().isOk())
            .andExpect(view().name("groups/form"))
            .andExpect(model().attributeExists("group"));
        
        verify(groupService, times(1)).findById(1L);
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testUpdateGroup() throws Exception {
        when(groupService.update(eq(1L), any(Group.class))).thenReturn(testGroup);
        
        mockMvc.perform(post("/groups/update/{id}", 1L)
                .with(csrf())
                .param("name", "ИВТ-41")
                .param("faculty", "Институт информационных технологий")
                .param("course", "4")
                .param("countStudent", "25")
                .param("countSubgroup", "2")
                .param("speciality.id", "1")
                .param("qualification.id", "1")
                .param("formEducation.id", "1"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/groups"));
        
        verify(groupService, times(1)).update(eq(1L), any(Group.class));
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testViewGroup() throws Exception {
        when(groupService.findById(1L)).thenReturn(testGroup);
        
        mockMvc.perform(get("/groups/view/{id}", 1L))
            .andExpect(status().isOk())
            .andExpect(view().name("groups/view"))
            .andExpect(model().attributeExists("group"));
        
        verify(groupService, times(1)).findById(1L);
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testDeleteGroup() throws Exception {
        doNothing().when(groupService).delete(1L);
        
        mockMvc.perform(get("/groups/delete/{id}", 1L)
                .with(csrf()))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/groups"));
        
        verify(groupService, times(1)).delete(1L);
    }
    
    @Test
    @WithMockUser(roles = "USER")
    void testListGroupsWhenEmpty() throws Exception {
        when(groupService.findAll()).thenReturn(Collections.emptyList());
        
        mockMvc.perform(get("/groups"))
            .andExpect(status().isOk())
            .andExpect(view().name("groups/list"))
            .andExpect(model().attributeExists("groups"));
        
        verify(groupService, times(1)).findAll();
    }
}