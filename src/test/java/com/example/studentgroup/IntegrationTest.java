package com.example.studentgroup;

import com.example.studentgroup.model.Speciality;
import com.example.studentgroup.repository.SpecialityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class IntegrationTest {
    
    @LocalServerPort
    private int port;
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Autowired
    private SpecialityRepository specialityRepository;
    
    private String baseUrl;
    
    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port;
        specialityRepository.deleteAll();
    }
    
    @Test
    void testHomePageAccessWithAuth() {
        ResponseEntity<String> response = restTemplate
            .withBasicAuth("user", "user123")
            .getForEntity(baseUrl + "/", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Информационная система");
    }
    
    @Test
    void testHomePageAccessWithoutAuth() {
        restTemplate = new TestRestTemplate();
        ResponseEntity<String> response = restTemplate
            .getForEntity(baseUrl + "/", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FOUND);
        assertThat(response.getHeaders().getLocation().toString()).contains("/login");
    }
    
    @Test
    void testLoginSuccess() {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("username", "user");
        formData.add("password", "user123");
        
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/x-www-form-urlencoded");
        
        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);
        
        ResponseEntity<String> response = restTemplate
            .withBasicAuth("user", "user123")
            .postForEntity(baseUrl + "/login", request, String.class);
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
    
    @Test
    void testDatabaseConnectionAndCRUD() {
        // Create
        Speciality speciality = new Speciality("Тестовое направление", "Тестовый профиль");
        Speciality saved = specialityRepository.save(speciality);
        assertThat(saved.getId()).isNotNull();
        
        // Read
        Speciality found = specialityRepository.findById(saved.getId()).orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getNameSpeciality()).isEqualTo("Тестовое направление");
        
        // Update
        found.setNameSpeciality("Обновленное направление");
        Speciality updated = specialityRepository.save(found);
        assertThat(updated.getNameSpeciality()).isEqualTo("Обновленное направление");
        
        // Delete
        specialityRepository.deleteById(saved.getId());
        assertThat(specialityRepository.findById(saved.getId())).isEmpty();
    }
    
    @Test
    void testGroupsPageAccess() {
        ResponseEntity<String> response = restTemplate
            .withBasicAuth("user", "user123")
            .getForEntity(baseUrl + "/groups", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Управление студенческими группами");
    }
    
    @Test
    void testSpecialitiesPageAccess() {
        ResponseEntity<String> response = restTemplate
            .withBasicAuth("user", "user123")
            .getForEntity(baseUrl + "/specialities", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("Направления подготовки");
    }
}